package com.disney.wdpro.sag.bag.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.views.DisneyVisaDiscountDisclaimerView;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.DisneyDiscountDelegateAdapter;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.databinding.DisneyDiscountDisclaimerItemBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter$DisneyDiscountViewHolder;", "Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "accessibilityItemListener", "<init>", "(Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter$DisneyDiscountViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter$DisneyDiscountViewHolder;Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "Companion", "Model", "DisneyDiscountViewHolder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DisneyDiscountDelegateAdapter implements c<DisneyDiscountViewHolder, Model> {
    public static final int VIEW_TYPE = 4208;

    @NotNull
    private final OnAccessibilityItemFocusedEvent accessibilityItemListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter$DisneyDiscountViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/sag/databinding/DisneyDiscountDisclaimerItemBinding;", "binding", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "accessibilityItemListener", "<init>", "(Lcom/disney/wdpro/sag/databinding/DisneyDiscountDisclaimerItemBinding;Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;)V", "Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/databinding/DisneyDiscountDisclaimerItemBinding;", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class DisneyDiscountViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final OnAccessibilityItemFocusedEvent accessibilityItemListener;

        @NotNull
        private final DisneyDiscountDisclaimerItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisneyDiscountViewHolder(@NotNull DisneyDiscountDisclaimerItemBinding disneyDiscountDisclaimerItemBinding, @NotNull OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent) {
            super(disneyDiscountDisclaimerItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(disneyDiscountDisclaimerItemBinding, "binding");
            Intrinsics.checkNotNullParameter(onAccessibilityItemFocusedEvent, "accessibilityItemListener");
            this.binding = disneyDiscountDisclaimerItemBinding;
            this.accessibilityItemListener = onAccessibilityItemFocusedEvent;
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ScanAndGoUtilsKt.onAccessibilityDelegateFocusedEvent(view, new Function1() { // from class: g60.a
                public final Object invoke(Object obj) {
                    return DisneyDiscountDelegateAdapter.DisneyDiscountViewHolder._init_$lambda$0(this.a, (View) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(DisneyDiscountViewHolder disneyDiscountViewHolder, View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent = disneyDiscountViewHolder.accessibilityItemListener;
            View view2 = ((RecyclerView.g0) disneyDiscountViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            onAccessibilityItemFocusedEvent.onAccessibilityFocused(view2);
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.binding.getRoot().setPadding(0, 0, 0, 0);
            DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView = this.binding.disneyVisaDiscountCartView;
            String disclaimer = model.getDisclaimer();
            if (disclaimer == null) {
                disclaimer = "";
            }
            disneyVisaDiscountDisclaimerView.setTextDisclaimer(disclaimer);
            this.binding.disneyVisaDiscountCartView.setIconDisclaimer(model.getIconRes());
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0006\u0010\u000e\u001a\u00020\u0003J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/DisneyDiscountDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "iconRes", "", "disclaimer", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getIconRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDisclaimer", "()Ljava/lang/String;", "getViewType", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements ScanAndGoParcelableViewType {

        @Nullable
        private final String disclaimer;

        @Nullable
        private final Integer iconRes;

        @NotNull
        public static final Parcelable.Creator<Model> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Model> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Model(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model[] newArray(int i) {
                return new Model[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Model() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Nullable
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        @Nullable
        public final Integer getIconRes() {
            return this.iconRes;
        }

        @Override // com.disney.wdpro.sag.common.ScanAndGoParcelableViewType
        public int getViewType() {
            return 4208;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(dest, "dest");
            Integer num = this.iconRes;
            if (num == null) {
                iIntValue = 0;
            } else {
                dest.writeInt(1);
                iIntValue = num.intValue();
            }
            dest.writeInt(iIntValue);
            dest.writeString(this.disclaimer);
        }

        public Model(@Nullable Integer num, @Nullable String str) {
            this.iconRes = num;
            this.disclaimer = str;
        }

        public /* synthetic */ Model(Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Integer.valueOf(R.drawable.icon_tag) : num, (i & 2) != 0 ? null : str);
        }
    }

    @Inject
    public DisneyDiscountDelegateAdapter(@NotNull OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent) {
        Intrinsics.checkNotNullParameter(onAccessibilityItemFocusedEvent, "accessibilityItemListener");
        this.accessibilityItemListener = onAccessibilityItemFocusedEvent;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public DisneyDiscountViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DisneyDiscountDisclaimerItemBinding disneyDiscountDisclaimerItemBindingInflate = DisneyDiscountDisclaimerItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(disneyDiscountDisclaimerItemBindingInflate, "inflate(...)");
        return new DisneyDiscountViewHolder(disneyDiscountDisclaimerItemBindingInflate, this.accessibilityItemListener);
    }

    public void onBindViewHolder(@NotNull DisneyDiscountViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}

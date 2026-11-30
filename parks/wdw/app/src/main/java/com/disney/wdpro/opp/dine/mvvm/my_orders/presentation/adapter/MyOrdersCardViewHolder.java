package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerCopyModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001,B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010!R\u0014\u0010$\u001a\u00020\u001b8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0014\u0010%\u001a\u00020\u001b8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001dR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "layoutId", "<init>", "(Landroid/view/ViewGroup;I)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerCopyModel;", "copyModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bindCopy", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerCopyModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "item", "bindFacilityInfo", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;)V", "bindStatus", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;", "listener", "bind", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;)V", "Landroid/view/View;", "card", "Landroid/view/View;", "getCard", "()Landroid/view/View;", "Landroid/widget/TextView;", "cardHeaderIcon", "Landroid/widget/TextView;", "cardHeaderText", "name", "getName", "()Landroid/widget/TextView;", "location", "getLocation", "primaryStatus", "secondaryStatus", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityLocationFormat", "Ljava/lang/String;", "Landroid/graphics/Typeface;", "avenirRoman", "Landroid/graphics/Typeface;", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MyOrdersCardViewHolder extends RecyclerView.g0 {
    public static final int $stable = 8;

    @NotNull
    private final Typeface avenirRoman;

    @NotNull
    private final View card;

    @NotNull
    private final TextView cardHeaderIcon;

    @NotNull
    private final TextView cardHeaderText;

    @NotNull
    private final String facilityLocationFormat;

    @NotNull
    private final TextView location;

    @NotNull
    private final TextView name;

    @JvmField
    @NotNull
    protected final TextView primaryStatus;

    @JvmField
    @NotNull
    protected final TextView secondaryStatus;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCardClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onCardClicked(@Nullable OppOrder oppOrder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyOrdersCardViewHolder(@NotNull ViewGroup viewGroup, int i) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.card = viewFindViewById;
        View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_cutlery);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cardHeaderIcon = (TextView) viewFindViewById2;
        View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.order_list_card_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.cardHeaderText = (TextView) viewFindViewById3;
        View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.name = (TextView) viewFindViewById4;
        View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.location = (TextView) viewFindViewById5;
        View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_status_primary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.primaryStatus = (TextView) viewFindViewById6;
        View viewFindViewById7 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_my_orders_status_secondary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.secondaryStatus = (TextView) viewFindViewById7;
        String string = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_facility_location_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.facilityLocationFormat = string;
        Typeface typefaceE = com.disney.wdpro.support.font.a.e(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(typefaceE, "getTWDCFontLightTypeface(...)");
        this.avenirRoman = typefaceE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0(Listener listener, MyOrderRecyclerModel myOrderRecyclerModel, View view) {
        listener.onCardClicked(myOrderRecyclerModel.getOppOrder());
    }

    private final void bindCopy(MyOrderRecyclerCopyModel copyModel) {
        if (copyModel == null) {
            return;
        }
        this.cardHeaderIcon.setText(copyModel.getHeaderIcon());
        this.cardHeaderText.setText(copyModel.getHeader());
    }

    private final void bindFacilityInfo(MyOrderRecyclerModel item) {
        this.name.setText(item.getName());
        TextView textView = this.location;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), this.facilityLocationFormat, Arrays.copyOf(new Object[]{item.getLocationParkResort(), item.getLocationLandArea()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    private final void bindStatus(MyOrderRecyclerModel item) {
        int state = item.getState();
        if (state != 1) {
            if (OppOrderUtils.isOrderInFinalizedState(state)) {
                TextView textView = this.primaryStatus;
                textView.setTextAppearance(textView.getContext(), R.style.sb_B2N);
                this.primaryStatus.setTypeface(this.avenirRoman);
            }
            ViewExtKt.j(this.primaryStatus);
            ViewExtKt.j(this.secondaryStatus);
            this.primaryStatus.setText(item.getPrimaryStatus());
            this.secondaryStatus.setText(item.getSecondaryStatus());
            return;
        }
        OrderArrivalWindowModel arrivalWindowModel = item.getArrivalWindowModel();
        if (item.hasArrivalWindow() && (arrivalWindowModel == null || !arrivalWindowModel.isActive())) {
            ViewExtKt.i(this.primaryStatus);
            ViewExtKt.i(this.secondaryStatus);
        } else {
            ViewExtKt.i(this.primaryStatus);
            ViewExtKt.j(this.secondaryStatus);
            this.secondaryStatus.setText(item.getSecondaryStatus());
        }
    }

    public final void bind(@NotNull final MyOrderRecyclerModel item, @Nullable final Listener listener) {
        Intrinsics.checkNotNullParameter(item, "item");
        bindFacilityInfo(item);
        bindStatus(item);
        bindCopy(item.getCopyModel());
        if (listener != null) {
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MyOrdersCardViewHolder.bind$lambda$0$0(listener, item, view);
                }
            });
        }
    }

    @NotNull
    public final View getCard() {
        return this.card;
    }

    @NotNull
    protected final TextView getLocation() {
        return this.location;
    }

    @NotNull
    protected final TextView getName() {
        return this.name;
    }
}

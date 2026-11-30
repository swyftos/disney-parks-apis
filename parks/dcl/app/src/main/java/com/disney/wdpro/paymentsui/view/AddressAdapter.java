package com.disney.wdpro.paymentsui.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R$id;
import com.disney.wdpro.R$layout;
import com.disney.wdpro.payments.models.Address;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.address.packet.MultipleAddresses;

/* JADX INFO: compiled from: AddressAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001$B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00052\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R.\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR6\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/AddressAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/paymentsui/view/AddressAdapter$AddressViewHolder;", "Lkotlin/Function1;", "Lcom/disney/wdpro/payments/models/Address;", "", "onAddressClickListener", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", Message.Thread.PARENT_ATTRIBUTE_NAME, "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/paymentsui/view/AddressAdapter$AddressViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/paymentsui/view/AddressAdapter$AddressViewHolder;I)V", "Lkotlin/jvm/functions/Function1;", "value", "selectedAddress", "Lcom/disney/wdpro/payments/models/Address;", "getSelectedAddress", "()Lcom/disney/wdpro/payments/models/Address;", "setSelectedAddress", "(Lcom/disney/wdpro/payments/models/Address;)V", "", "addressList", "Ljava/util/List;", "getAddressList", "()Ljava/util/List;", "setAddressList", "(Ljava/util/List;)V", "AddressViewHolder", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddressAdapter extends RecyclerView.Adapter<AddressViewHolder> {
    private List<? extends Address> addressList;
    private final Function1<Address, Unit> onAddressClickListener;
    private Address selectedAddress;

    /* JADX WARN: Multi-variable type inference failed */
    public AddressAdapter(Function1<? super Address, Unit> onAddressClickListener) {
        Intrinsics.checkNotNullParameter(onAddressClickListener, "onAddressClickListener");
        this.onAddressClickListener = onAddressClickListener;
        this.addressList = CollectionsKt.emptyList();
    }

    public final Address getSelectedAddress() {
        return this.selectedAddress;
    }

    public final void setSelectedAddress(Address address) {
        this.selectedAddress = address;
        notifyDataSetChanged();
    }

    public final void setAddressList(List<? extends Address> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.addressList = value;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AddressViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_address, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…m_address, parent, false)");
        return new AddressViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.addressList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AddressViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Address address = (Address) CollectionsKt.getOrNull(this.addressList, position);
        if (address != null) {
            holder.bind(address);
        }
    }

    /* JADX INFO: compiled from: AddressAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/AddressAdapter$AddressViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/paymentsui/view/AddressAdapter;Landroid/view/View;)V", Bind.ELEMENT, "", MultipleAddresses.Address.ELEMENT, "Lcom/disney/wdpro/payments/models/Address;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class AddressViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ AddressAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddressViewHolder(AddressAdapter addressAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = addressAdapter;
        }

        public final void bind(final Address address) {
            Intrinsics.checkNotNullParameter(address, "address");
            View view = this.itemView;
            final AddressAdapter addressAdapter = this.this$0;
            ((TextView) view.findViewById(R$id.addressFirstLine)).setText(address.getAddressLine1());
            ((TextView) view.findViewById(R$id.addressSecondLine)).setText(address.getCity() + ", " + address.getStateProvince() + SafeJsonPrimitive.NULL_CHAR + address.getPostalCode());
            ((RadioButton) view.findViewById(R$id.addressRadioButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.AddressAdapter$AddressViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AddressAdapter.AddressViewHolder.bind$lambda$2$lambda$0(addressAdapter, address, view2);
                }
            });
            ((RelativeLayout) view.findViewById(R$id.addressContainer)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.AddressAdapter$AddressViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AddressAdapter.AddressViewHolder.bind$lambda$2$lambda$1(addressAdapter, address, view2);
                }
            });
            ((RadioButton) view.findViewById(R$id.addressRadioButton)).setChecked(Intrinsics.areEqual(address, addressAdapter.getSelectedAddress()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2$lambda$0(AddressAdapter this$0, Address address, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(address, "$address");
            this$0.setSelectedAddress(address);
            this$0.notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2$lambda$1(AddressAdapter this$0, Address address, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(address, "$address");
            this$0.onAddressClickListener.invoke(address);
        }
    }
}

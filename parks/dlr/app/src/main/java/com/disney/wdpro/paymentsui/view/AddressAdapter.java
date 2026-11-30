package com.disney.wdpro.paymentsui.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.payments.models.Address;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001'B)\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00052\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R.\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040 2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/paymentsui/view/AddressAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/paymentsui/view/AddressAdapter$AddressViewHolder;", "Lkotlin/Function1;", "Lcom/disney/wdpro/payments/models/Address;", "", "onAddressClickListener", "Lkotlin/Function0;", "onAddressSelectedListener", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/paymentsui/view/AddressAdapter$AddressViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/paymentsui/view/AddressAdapter$AddressViewHolder;I)V", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "value", "selectedAddress", "Lcom/disney/wdpro/payments/models/Address;", "getSelectedAddress", "()Lcom/disney/wdpro/payments/models/Address;", "setSelectedAddress", "(Lcom/disney/wdpro/payments/models/Address;)V", "", "addressList", "Ljava/util/List;", "getAddressList", "()Ljava/util/List;", "setAddressList", "(Ljava/util/List;)V", "AddressViewHolder", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddressAdapter extends RecyclerView.h<AddressViewHolder> {

    @NotNull
    private List<? extends Address> addressList;

    @NotNull
    private final Function1<Address, Unit> onAddressClickListener;

    @NotNull
    private final Function0<Unit> onAddressSelectedListener;

    @Nullable
    private Address selectedAddress;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/AddressAdapter$AddressViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lrm/t;", "cardBinding", "<init>", "(Lcom/disney/wdpro/paymentsui/view/AddressAdapter;Lrm/t;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "", "bind", "(Lcom/disney/wdpro/payments/models/Address;)V", "binding", "Lrm/t;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AddressViewHolder extends RecyclerView.g0 {

        @NotNull
        private rm.t binding;
        final /* synthetic */ AddressAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddressViewHolder(@NotNull AddressAdapter addressAdapter, rm.t tVar) {
            super(tVar.b());
            Intrinsics.checkNotNullParameter(tVar, "cardBinding");
            this.this$0 = addressAdapter;
            this.binding = tVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(AddressAdapter addressAdapter, Address address, View view) {
            addressAdapter.setSelectedAddress(address);
            addressAdapter.notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(AddressAdapter addressAdapter, Address address, View view) {
            addressAdapter.setSelectedAddress(address);
            addressAdapter.notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$2(AddressAdapter addressAdapter, Address address, View view) {
            addressAdapter.onAddressClickListener.invoke(address);
        }

        public final void bind(@NotNull final Address address) {
            Intrinsics.checkNotNullParameter(address, "address");
            rm.t tVar = this.binding;
            final AddressAdapter addressAdapter = this.this$0;
            tVar.addressFirstLine.setText(address.getAddressLine1());
            tVar.addressSecondLine.setText(address.getCity() + ", " + address.getStateProvince() + " " + address.getPostalCode());
            tVar.addressRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddressAdapter.AddressViewHolder.bind$lambda$0$0(addressAdapter, address, view);
                }
            });
            tVar.addressContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddressAdapter.AddressViewHolder.bind$lambda$0$1(addressAdapter, address, view);
                }
            });
            tVar.addressSelectEditCarrot.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddressAdapter.AddressViewHolder.bind$lambda$0$2(addressAdapter, address, view);
                }
            });
            tVar.addressRadioButton.setChecked(Intrinsics.areEqual(address, addressAdapter.getSelectedAddress()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AddressAdapter(@NotNull Function1<? super Address, Unit> function1, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function1, "onAddressClickListener");
        Intrinsics.checkNotNullParameter(function0, "onAddressSelectedListener");
        this.onAddressClickListener = function1;
        this.onAddressSelectedListener = function0;
        this.addressList = CollectionsKt.emptyList();
    }

    @NotNull
    public final List<Address> getAddressList() {
        return this.addressList;
    }

    public int getItemCount() {
        return this.addressList.size();
    }

    @Nullable
    public final Address getSelectedAddress() {
        return this.selectedAddress;
    }

    public final void setAddressList(@NotNull List<? extends Address> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.addressList = list;
        notifyDataSetChanged();
    }

    public final void setSelectedAddress(@Nullable Address address) {
        this.selectedAddress = address;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull AddressViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Address address = (Address) CollectionsKt.getOrNull(this.addressList, position);
        if (address != null) {
            holder.bind(address);
        }
    }

    @NotNull
    public AddressViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        rm.t tVarC = rm.t.c(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(tVarC, "inflate(...)");
        return new AddressViewHolder(this, tVarC);
    }
}

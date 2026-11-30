package com.disney.wdpro.opp.dine.data.services.order.wrapper;

import com.disney.wdpro.opp.dine.data.services.order.mappers.VnCart2Mapper;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.google.common.base.p;
import com.google.common.base.y;
import com.venuenext.vncore.error.VNError;
import com.venuenext.vndisneywrapper.FMDataFacade;
import com.venuenext.vnfmdata.data.Menu;
import com.venuenext.vnfmdata.data.Stand;
import com.venuenext.vnfmdata.data.cart.Cart2;
import com.venuenext.vnfmdata.data.cart.Cart2Entry;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class VNCart2Wrapper implements Serializable {
    private static final long serialVersionUID = 1;
    private final Cart2 vnCart;

    public VNCart2Wrapper(String str, Stand stand, Menu menu) {
        this.vnCart = FMDataFacade.getInstance().createCart(str, stand, menu);
    }

    public p<VNErrorWrapper> addEntry(CartEntry cartEntry, int i) {
        return addEntry(cartEntry, null, i);
    }

    public p<VNErrorWrapper> decreaseQtyOrRemoveEntry(CartEntry cartEntry, boolean z) {
        Cart2Entry cart2EntryHasEntry = this.vnCart.hasEntry(VnCart2Mapper.mapToVnCartEntry(cartEntry, this.vnCart));
        String linkedParentCartEntryId = cartEntry.getLinkedParentCartEntryId();
        if (cart2EntryHasEntry == null) {
            return p.e(new VNErrorWrapper("Failed to remove the item. Unable to find in Cart."));
        }
        int quantity = cart2EntryHasEntry.getQuantity();
        if (quantity <= 1 || z) {
            if (!y.b(linkedParentCartEntryId)) {
                this.vnCart.unlinkEntry(cart2EntryHasEntry.getEntryIdentifier(), linkedParentCartEntryId);
            }
            this.vnCart.removeEntry(cart2EntryHasEntry);
        } else {
            cart2EntryHasEntry.setQuantity(quantity - 1);
        }
        return p.a();
    }

    public int getAlcoholQuantity() {
        return this.vnCart.getTotalAlcoholQuantity();
    }

    public p<VNErrorWrapper> removeAllFromEntry(CartEntry cartEntry) {
        return decreaseQtyOrRemoveEntry(cartEntry, true);
    }

    public void setMenu(Menu menu) {
        this.vnCart.setMenu(menu);
    }

    public void setStand(Stand stand) {
        this.vnCart.setStand(stand);
    }

    public p<VNErrorWrapper> addEntry(CartEntry cartEntry, CartEntry cartEntry2, int i) {
        Cart2Entry cart2EntryMapToVnCartEntry = VnCart2Mapper.mapToVnCartEntry(cartEntry, cartEntry2, this.vnCart);
        cart2EntryMapToVnCartEntry.setQuantity(i);
        VNError vNErrorAddEntry = this.vnCart.addEntry(cart2EntryMapToVnCartEntry);
        return (vNErrorAddEntry == null || VNErrorWrapper.isVNAlcoholWarning(vNErrorAddEntry)) ? p.a() : p.e(new VNErrorWrapper(vNErrorAddEntry));
    }

    public p<VNErrorWrapper> decreaseQtyOrRemoveEntry(CartEntry cartEntry) {
        return decreaseQtyOrRemoveEntry(cartEntry, false);
    }
}

package com.disney.wdpro.ticketcommerce.ui.adapters;

/* JADX INFO: loaded from: classes28.dex */
class BaseCommerceRecyclerViewAdapter extends com.disney.wdpro.commons.adapter.b {
    BaseCommerceRecyclerViewAdapter() {
    }

    <T extends com.disney.wdpro.commons.adapter.g> T getViewTypeByPosition(int i) {
        if (i == -1) {
            return null;
        }
        return (T) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
    }

    int indexOf(int i) {
        for (int i2 = 0; i2 < ((com.disney.wdpro.commons.adapter.e) this).items.size(); i2++) {
            if (((com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i2)).getViewType() == i) {
                return i2;
            }
        }
        return -1;
    }

    int indexOfLastItem(int i) {
        for (int size = ((com.disney.wdpro.commons.adapter.e) this).items.size() - 1; size >= 0; size--) {
            if (((com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(size)).getViewType() == i) {
                return size;
            }
        }
        return -1;
    }

    int indexOf(int i, int i2) {
        int i3 = 1;
        for (int i4 = 0; i4 < ((com.disney.wdpro.commons.adapter.e) this).items.size(); i4++) {
            if (((com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i4)).getViewType() == i) {
                if (i3 == i2) {
                    return i4;
                }
                i3++;
            }
        }
        return -1;
    }
}

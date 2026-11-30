package com.disney.wdpro.tangram.core.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.tangram.core.protocol.ControlBinder;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.structure.card.LinearCard;
import com.disney.wdpro.tangram.structure.card.grid.GridCard;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutManager;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class BinderViewHolder<B, V extends View> extends RecyclerView.ViewHolder implements VirtualLayoutManager.CacheViewHolder {
    public ControlBinder<B, V> controller;
    public B data;
    public V itemView;
    public ConcurrentHashMap<B, Card> mCellCardMap;

    public BinderViewHolder(V v, ControlBinder<B, V> controlBinder) {
        super(v);
        this.mCellCardMap = new ConcurrentHashMap<>(128);
        this.itemView = v;
        this.controller = controlBinder;
    }

    public void bind(B b) {
        this.controller.mountView(b, this.itemView);
        this.data = b;
    }

    public void bind(B b, Card card) {
        bind(b);
        this.mCellCardMap.put(b, card);
    }

    public boolean isNeedAttachedEvent(Card card) {
        return (card instanceof GridCard) || (card instanceof LinearCard);
    }

    @Override // com.disney.wdpro.tangram.vlayout.VirtualLayoutManager.CacheViewHolder
    public boolean needCached() {
        B b = this.data;
        if (b instanceof CacheItem) {
            return ((CacheItem) b).isStableCache();
        }
        return false;
    }

    public void unbind() {
        B b = this.data;
        if (b != null) {
            this.controller.unmountView(b, this.itemView);
            this.mCellCardMap.remove(this.data);
        }
    }

    public void viewAttachedFromWindow() {
        Card card;
        if (this.mCellCardMap.get(this.data) != null && (card = this.mCellCardMap.get(this.data)) != null && isNeedAttachedEvent(card)) {
            card.viewAttachedFromWindow();
        }
        this.controller.viewAttachedFromWindow(this.data, this.itemView);
    }

    public void viewDetachedFromWindow() {
        this.controller.viewDetachedFromWindow(this.data, this.itemView);
    }
}

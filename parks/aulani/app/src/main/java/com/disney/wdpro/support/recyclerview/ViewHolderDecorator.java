package com.disney.wdpro.support.recyclerview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class ViewHolderDecorator extends RecyclerView.ViewHolder {
    private final RecyclerView.ViewHolder viewHolder;
    private final Map<Class, Object> viewHolderMap;

    protected ViewHolderDecorator(RecyclerView.ViewHolder viewHolder, ViewGroup itemView) {
        super(itemView);
        this.viewHolderMap = new HashMap();
        this.viewHolder = viewHolder;
    }

    public RecyclerView.ViewHolder getViewHolder() {
        return this.viewHolder;
    }

    public <T> T getViewHolderByType(Class<T> type) {
        if (this.viewHolderMap.containsKey(type)) {
            return type.cast(this.viewHolderMap.get(type));
        }
        if (type.isInstance(this)) {
            this.viewHolderMap.put(type, this);
            return type.cast(this);
        }
        RecyclerView.ViewHolder viewHolder = this.viewHolder;
        if (viewHolder instanceof ViewHolderDecorator) {
            Object viewHolderByType = ((ViewHolderDecorator) viewHolder).getViewHolderByType(type);
            this.viewHolderMap.put(type, viewHolderByType);
            return type.cast(viewHolderByType);
        }
        if (!type.isInstance(viewHolder)) {
            return null;
        }
        this.viewHolderMap.put(type, this.viewHolder);
        return type.cast(this.viewHolder);
    }

    public static <T> T getViewHolderByType(RecyclerView.ViewHolder viewHolder, Class<T> cls) {
        if (viewHolder != null && cls != null) {
            if (viewHolder instanceof ViewHolderDecorator) {
                return (T) ((ViewHolderDecorator) viewHolder).getViewHolderByType(cls);
            }
            if (cls.isInstance(viewHolder)) {
                return cls.cast(viewHolder);
            }
        }
        return null;
    }
}

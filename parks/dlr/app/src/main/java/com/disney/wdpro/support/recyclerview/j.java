package com.disney.wdpro.support.recyclerview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class j extends RecyclerView.g0 {
    private final RecyclerView.g0 viewHolder;
    private final Map<Class, Object> viewHolderMap;

    protected j(RecyclerView.g0 g0Var, ViewGroup viewGroup) {
        super(viewGroup);
        this.viewHolderMap = new HashMap();
        this.viewHolder = g0Var;
    }

    public RecyclerView.g0 getViewHolder() {
        return this.viewHolder;
    }

    public <T> T getViewHolderByType(Class<T> cls) {
        if (this.viewHolderMap.containsKey(cls)) {
            return cls.cast(this.viewHolderMap.get(cls));
        }
        if (cls.isInstance(this)) {
            this.viewHolderMap.put(cls, this);
            return cls.cast(this);
        }
        RecyclerView.g0 g0Var = this.viewHolder;
        if (g0Var instanceof j) {
            Object viewHolderByType = ((j) g0Var).getViewHolderByType(cls);
            this.viewHolderMap.put(cls, viewHolderByType);
            return cls.cast(viewHolderByType);
        }
        if (!cls.isInstance(g0Var)) {
            return null;
        }
        this.viewHolderMap.put(cls, this.viewHolder);
        return cls.cast(this.viewHolder);
    }

    public static <T> T getViewHolderByType(RecyclerView.g0 g0Var, Class<T> cls) {
        if (g0Var != null && cls != null) {
            if (g0Var instanceof j) {
                return (T) ((j) g0Var).getViewHolderByType(cls);
            }
            if (cls.isInstance(g0Var)) {
                return cls.cast(g0Var);
            }
        }
        return null;
    }
}

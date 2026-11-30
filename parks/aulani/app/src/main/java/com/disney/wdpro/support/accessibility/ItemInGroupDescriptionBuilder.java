package com.disney.wdpro.support.accessibility;

import android.content.Context;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.support.accessibility.GroupAccessibilityProvider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ItemInGroupDescriptionBuilder<T extends RecyclerViewType, G extends GroupAccessibilityProvider<T>> implements LazyContentDescriptionProvider {
    private String prefix;
    private GroupAccessibilityProvider<T> provider;
    private String suffix;
    private T viewType;

    /* JADX WARN: Multi-variable type inference failed */
    public ItemInGroupDescriptionBuilder(G provider, T viewType) {
        this.provider = provider;
        this.viewType = viewType;
    }

    public ItemInGroupDescriptionBuilder<T, G> setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }

    public ItemInGroupDescriptionBuilder<T, G> setSuffix(String suffix) {
        this.suffix = suffix;
        return this;
    }

    public String build(Context context) {
        return new ContentDescriptionBuilder(context).appendWithSeparator(this.prefix).appendPosition(this.provider.positionInGroup(this.viewType), this.provider.size(this.viewType)).appendWithSeparator(this.suffix).toString();
    }

    @Override // com.disney.wdpro.support.accessibility.LazyContentDescriptionProvider
    public String getDescription(Context context) {
        return build(context);
    }
}

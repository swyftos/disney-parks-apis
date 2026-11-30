package com.disney.wdpro.support.accessibility;

import android.content.Context;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.GroupAccessibilityProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ItemInGroupDescriptionBuilder<T extends RecyclerViewType, G extends GroupAccessibilityProvider<T>> implements LazyContentDescriptionProvider {
    private String prefix;
    private GroupAccessibilityProvider<T> provider;
    private String suffix;
    private T viewType;

    /* JADX WARN: Multi-variable type inference failed */
    public ItemInGroupDescriptionBuilder(G g, T t) {
        this.provider = g;
        this.viewType = t;
    }

    public String build(Context context) {
        return new ContentDescriptionBuilder(context).append(this.prefix).appendWithSeparator(String.valueOf(this.provider.positionInGroup(this.viewType))).append(R.string.accessibility_of_suffix).append(String.valueOf(this.provider.size(this.viewType))).appendWithSeparator(this.suffix).toString();
    }

    @Override // com.disney.wdpro.support.accessibility.LazyContentDescriptionProvider
    public String getDescription(Context context) {
        return build(context);
    }

    public ItemInGroupDescriptionBuilder<T, G> setPrefix(String str) {
        this.prefix = str;
        return this;
    }

    public ItemInGroupDescriptionBuilder<T, G> setSuffix(String str) {
        this.suffix = str;
        return this;
    }
}

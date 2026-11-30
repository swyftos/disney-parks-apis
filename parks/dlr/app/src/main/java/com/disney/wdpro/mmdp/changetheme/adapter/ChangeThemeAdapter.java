package com.disney.wdpro.mmdp.changetheme.adapter;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.changetheme.di.MmdpChangeDesignModule;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u001c\b\u0001\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bR.\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/adapter/ChangeThemeAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "value", "selectionInformationObserver", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "getSelectionInformationObserver", "()Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "setSelectionInformationObserver", "(Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class ChangeThemeAdapter extends e<g> {

    @Nullable
    private ThemeCategoryListDelegate.SelectionInformationObserver selectionInformationObserver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ChangeThemeAdapter(@Named(MmdpChangeDesignModule.DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Nullable
    public final ThemeCategoryListDelegate.SelectionInformationObserver getSelectionInformationObserver() {
        return this.selectionInformationObserver;
    }

    public final void setSelectionInformationObserver(@Nullable ThemeCategoryListDelegate.SelectionInformationObserver selectionInformationObserver) {
        this.selectionInformationObserver = selectionInformationObserver;
        Object objE = ((e) this).delegateAdapters.e(401);
        ThemeCategoryListDelegate themeCategoryListDelegate = objE instanceof ThemeCategoryListDelegate ? (ThemeCategoryListDelegate) objE : null;
        if (themeCategoryListDelegate != null) {
            themeCategoryListDelegate.setSelectionInformationObserver(selectionInformationObserver);
        }
    }
}

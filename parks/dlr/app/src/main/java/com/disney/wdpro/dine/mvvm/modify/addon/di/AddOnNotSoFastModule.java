package com.disney.wdpro.dine.mvvm.modify.addon.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnNotSoFastAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnNotSoFastTitleViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import com.disney.wdpro.dine.mvvm.common.binder.EmptyViewBinder;
import com.disney.wdpro.support.recyclerview.a;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J3\u0010&\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0006\u0010\u0010\u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J+\u0010.\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0!H\u0007¢\u0006\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/addon/di/AddOnNotSoFastModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "providesAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA;", "addOnSummaryHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderAccessibilityDA;", "accessibilityDA", "provideAddOnSummaryHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;", "addOnSummaryProductHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;", "provideAddOnSummaryItemHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;", "addOnSummaryProductDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;", "provideAddOnSummaryItemDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;", "addOnSummaryProductQuantityDA", "provideAddOnSummaryQuantityDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastTitleViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastTitleViewBinder$Model;", "delegateAdapter", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastAccessibilityDA;", "provideAddOnNotSoFastTitleViewBinder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;", "horizontalGrayLineDA", "provideGrayLineDelegateAdapter", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/binder/EmptyViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/EmptyViewBinder$Model;", "provideEmptyDelegateAdapter", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnNotSoFastModule {

    @NotNull
    public static final String ADAPTER = "ADD_ON_NOT_SO_FAST_ADAPTER";

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "ADD_ON_NOT_SO_FAST_ADAPTER_MAP";

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnNotSoFastTitleViewBinder(@NotNull WiredDelegateAdapter<AddOnNotSoFastTitleViewBinder, AddOnNotSoFastTitleViewBinder.Model> delegateAdapter, @NotNull AddOnNotSoFastAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(delegateAdapter, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryHeaderDA(@NotNull AddOnSummaryHeaderDA addOnSummaryHeaderDA, @NotNull AddOnSummaryHeaderAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryHeaderDA, "addOnSummaryHeaderDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryHeaderDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryItemDA(@NotNull AddOnSummaryProductDA addOnSummaryProductDA, @NotNull AddOnSummaryProductAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductDA, "addOnSummaryProductDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryProductDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryItemHeaderDA(@NotNull AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, @NotNull AddOnSummaryProductHeaderAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductHeaderDA, "addOnSummaryProductHeaderDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryProductHeaderDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryQuantityDA(@NotNull AddOnSummaryProductQuantityDA addOnSummaryProductQuantityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductQuantityDA, "addOnSummaryProductQuantityDA");
        return addOnSummaryProductQuantityDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideEmptyDelegateAdapter(@NotNull WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideGrayLineDelegateAdapter(@NotNull HorizontalGrayLineDA horizontalGrayLineDA) {
        Intrinsics.checkNotNullParameter(horizontalGrayLineDA, "horizontalGrayLineDA");
        return horizontalGrayLineDA;
    }

    @Named(ADAPTER)
    @NotNull
    public final e<g> providesAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new e<>(map);
    }
}

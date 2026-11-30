package com.disney.wdpro.dinecheckin.walkup.search.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.analytics.ParkContextServiceImpl;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LandingMessageDA;
import com.disney.wdpro.dinecheckin.dine.adapter.da.PreciseLocationServiceDA;
import com.disney.wdpro.dinecheckin.dine.adapter.da.ResultsHeaderDA;
import com.disney.wdpro.dinecheckin.dine.adapter.da.SimpleHeaderDA;
import com.disney.wdpro.dinecheckin.dine.adapter.da.SimpleTextDA;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.EmptyWalkUpListDA;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.LoaderMessageDA;
import com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchFragment;
import com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchViewModel;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultsAdapter;
import com.disney.wdpro.fnb.commons.k;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u00020\t2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/di/WalkUpSearchModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultsAdapter;", "provideAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultsAdapter;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/LoaderMessageDA;", "delegateAdapter", "provideLoaderMessageDA", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/LoaderMessageDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA;", "providePreciseLocationServiceDA", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LandingMessageDA;", "provideLandingMessageDA", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LandingMessageDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/ResultsHeaderDA;", "provideResultsHeaderDA", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/ResultsHeaderDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleHeaderDA;", "provideSimpleHeaderDA", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleHeaderDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextDA;", "provideSimpleTextDA", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA;", "provideEmptyWalkUpListDA", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA;", "provideWalkUpSearchResultDA", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/analytics/ParkContextServiceImpl;", "impl", "Ljp/c;", "provideParkContextService", "(Lcom/disney/wdpro/dinecheckin/analytics/ParkContextServiceImpl;)Ljp/c;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpSearchModule {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "WalkUpSearchModuleDelegateAdapterMap";

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/di/WalkUpSearchModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchViewModel;", "factory", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ActionListener;", "provideWalkUpSearchResultDAAction", "(Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ActionListener;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ActionListener;", "providePreciseLocationServicesAction", "(Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ActionListener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWalkUpSearchModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpSearchModule.kt\ncom/disney/wdpro/dinecheckin/walkup/search/di/WalkUpSearchModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,120:1\n13#2,3:121\n16#2:125\n13#2,3:126\n16#2:130\n13#3:124\n13#3:129\n*S KotlinDebug\n*F\n+ 1 WalkUpSearchModule.kt\ncom/disney/wdpro/dinecheckin/walkup/search/di/WalkUpSearchModule$Companion\n*L\n112#1:121,3\n112#1:125\n118#1:126,3\n118#1:130\n112#1:124\n118#1:129\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PreciseLocationServiceDA.ActionListener providePreciseLocationServicesAction(@NotNull WalkUpSearchFragment fragment, @NotNull k<WalkUpSearchViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WalkUpSearchViewModel.class);
        }

        @NotNull
        public final WalkUpSearchResultDA.ActionListener provideWalkUpSearchResultDAAction(@NotNull WalkUpSearchFragment fragment, @NotNull k<WalkUpSearchViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WalkUpSearchViewModel.class);
        }

        private Companion() {
        }
    }

    @NotNull
    public final WalkUpSearchResultsAdapter provideAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new WalkUpSearchResultsAdapter(map);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideEmptyWalkUpListDA(@NotNull EmptyWalkUpListDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLandingMessageDA(@NotNull LandingMessageDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLoaderMessageDA(@NotNull LoaderMessageDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @NotNull
    public final jp.c provideParkContextService(@NotNull ParkContextServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> providePreciseLocationServiceDA(@NotNull PreciseLocationServiceDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideResultsHeaderDA(@NotNull ResultsHeaderDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSimpleHeaderDA(@NotNull SimpleHeaderDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSimpleTextDA(@NotNull SimpleTextDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideWalkUpSearchResultDA(@NotNull WalkUpSearchResultDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }
}

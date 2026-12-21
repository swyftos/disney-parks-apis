package com.go.disney.disneycruise.athome.di;

import android.content.Context;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.athome.adapter.AtHomePreferenceCenterAdapter;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.preferencecenter.PreferenceCenterDataManager;
import com.go.disney.disneycruise.athome.data.preferencecenter.PreferenceCenterDataManagerImp;
import com.go.disney.disneycruise.athome.fragment.AtHomePreferenceCenterFragment;
import com.go.disney.disneycruise.common.adapter.CommonDescriptionViewDA;
import com.go.disney.disneycruise.common.adapter.CommonLoaderViewDA;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.CommonTitleViewDA;
import com.go.disney.disneycruise.common.adapter.ListItemDividerDA;
import com.go.disney.disneycruise.common.adapter.ToggleViewDA;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import dagger.Module;
import dagger.Provides;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomePreferenceCenterModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\b\u001a\u00020\t2!\b\u0001\u0010\n\u001a\u001b\u0012\u0004\u0012\u00020\f\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r¢\u0006\u0002\b\u000e0\u000bH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0018\u0010\u0013\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\rH\u0007J\u0010\u0010\u0017\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\rH\u0007J\u0018\u0010\u0018\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010\u0014\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\rH\u0007J\u0010\u0010\u001b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\rH\u0007J\b\u0010\u001c\u001a\u00020\u0019H\u0007J\b\u0010\u001d\u001a\u00020\u0015H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/athome/di/AtHomePreferenceCenterModule;", "", "context", "Landroid/content/Context;", "fragment", "Lcom/go/disney/disneycruise/athome/fragment/AtHomePreferenceCenterFragment;", "<init>", "(Landroid/content/Context;Lcom/go/disney/disneycruise/athome/fragment/AtHomePreferenceCenterFragment;)V", "providePreferenceCenterAdapter", "Lcom/go/disney/disneycruise/athome/adapter/AtHomePreferenceCenterAdapter;", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lkotlin/jvm/JvmSuppressWildcards;", "providePreferenceCenterDataManager", "Lcom/go/disney/disneycruise/athome/data/preferencecenter/PreferenceCenterDataManager;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "providePreferenceCenterHeaderDelegateAdapter", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$CloseButtonListener;", "providePreferenceCenterTitleDelegateAdapter", "providePreferenceCenterDescriptionDelegateAdapter", "provideToggleViewDelegateAdapter", "Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA$ToggleListener;", "provideLoaderViewDelegateAdapter", "provideListItemDividerDelegateAdapter", "provideToggleViewDelegateActionsListener", "provideCloseButtonListener", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class AtHomePreferenceCenterModule {
    private static final String PREFERENCE_CENTER_DELEGATE_ADAPTER_MAP = "PreferenceCenterDelegateAdapterMap";
    private final Context context;
    private final AtHomePreferenceCenterFragment fragment;
    public static final int $stable = 8;

    public AtHomePreferenceCenterModule(Context context, AtHomePreferenceCenterFragment atHomePreferenceCenterFragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(atHomePreferenceCenterFragment, "fragment");
        this.context = context;
        this.fragment = atHomePreferenceCenterFragment;
    }

    @Provides
    public final AtHomePreferenceCenterAdapter providePreferenceCenterAdapter(@Named(PREFERENCE_CENTER_DELEGATE_ADAPTER_MAP) Map<Integer, DelegateAdapter<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX);
        return new AtHomePreferenceCenterAdapter(map, this.context);
    }

    @Provides
    public final PreferenceCenterDataManager providePreferenceCenterDataManager(ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        return new PreferenceCenterDataManagerImp(resourceProvider);
    }

    @Provides
    @Named(PREFERENCE_CENTER_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> providePreferenceCenterHeaderDelegateAdapter(CommonLottieViewDA.CloseButtonListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return new CommonLottieViewDA(listener);
    }

    @Provides
    @Named(PREFERENCE_CENTER_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> providePreferenceCenterTitleDelegateAdapter() {
        return new CommonTitleViewDA();
    }

    @Provides
    @Named(PREFERENCE_CENTER_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> providePreferenceCenterDescriptionDelegateAdapter() {
        return new CommonDescriptionViewDA();
    }

    @Provides
    @Named(PREFERENCE_CENTER_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> provideToggleViewDelegateAdapter(ToggleViewDA.ToggleListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return new ToggleViewDA(listener);
    }

    @Provides
    @Named(PREFERENCE_CENTER_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> provideLoaderViewDelegateAdapter() {
        return new CommonLoaderViewDA();
    }

    @Provides
    @Named(PREFERENCE_CENTER_DELEGATE_ADAPTER_MAP)
    public final DelegateAdapter<?, ?> provideListItemDividerDelegateAdapter() {
        return new ListItemDividerDA();
    }

    @Provides
    public final ToggleViewDA.ToggleListener provideToggleViewDelegateActionsListener() {
        return this.fragment;
    }

    @Provides
    public final CommonLottieViewDA.CloseButtonListener provideCloseButtonListener() {
        return this.fragment;
    }
}

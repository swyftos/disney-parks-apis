package com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation;

import androidx.compose.ui.graphics.i0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.util.UrlBuilder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.e;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u001dB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/data/services/util/UrlBuilder;", "urlBuilder", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/util/UrlBuilder;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "createHybridWebConfig", "(Ljava/lang/String;)Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initWebDiningScreen", "(Ljava/lang/String;)V", "onLoadUrlError", "()V", "Lcom/disney/wdpro/opp/dine/data/services/util/UrlBuilder;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents;", "diningMenuEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Ljava/lang/String;", "Landroidx/lifecycle/m0;", "getDiningMenuEvents", "()Landroidx/lifecycle/m0;", "diningMenuEvents", "Companion", "MobileOrderDiningMenuEvents", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDiningMenuHybridViewModel extends r1 {

    @NotNull
    private static final String ENTRY_POINT_WEB_DINING_MENU = "diningMenu";

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderDiningMenuEvents> diningMenuEventsMutableLiveData;

    @Nullable
    private String facilityId;

    @NotNull
    private final UrlBuilder urlBuilder;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ShowWebDiningMenu", "LoadUrlError", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents$LoadUrlError;", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents$ShowWebDiningMenu;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderDiningMenuEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents$LoadUrlError;", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents;", "Lrp/e;", "model", "<init>", "(Lrp/e;)V", "Lrp/e;", "getModel", "()Lrp/e;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoadUrlError extends MobileOrderDiningMenuEvents {
            public static final int $stable = e.$stable;

            @NotNull
            private final e model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadUrlError(@NotNull e eVar) {
                super(null);
                Intrinsics.checkNotNullParameter(eVar, "model");
                this.model = eVar;
            }

            @NotNull
            public final e getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents$ShowWebDiningMenu;", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents;", "heading", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startEntryPoint", "config", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "plugins", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Ljava/util/List;)V", "getHeading", "()Ljava/lang/String;", "getStartEntryPoint", "getConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getPlugins", "()Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowWebDiningMenu extends MobileOrderDiningMenuEvents {
            public static final int $stable = 8;

            @NotNull
            private final HybridWebConfig config;

            @NotNull
            private final String heading;

            @NotNull
            private final List<Class<? extends Plugin>> plugins;

            @NotNull
            private final String startEntryPoint;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public ShowWebDiningMenu(@NotNull String str, @NotNull String str2, @NotNull HybridWebConfig hybridWebConfig, @NotNull List<? extends Class<? extends Plugin>> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "heading");
                Intrinsics.checkNotNullParameter(str2, "startEntryPoint");
                Intrinsics.checkNotNullParameter(hybridWebConfig, "config");
                Intrinsics.checkNotNullParameter(list, "plugins");
                this.heading = str;
                this.startEntryPoint = str2;
                this.config = hybridWebConfig;
                this.plugins = list;
            }

            @NotNull
            public final HybridWebConfig getConfig() {
                return this.config;
            }

            @NotNull
            public final String getHeading() {
                return this.heading;
            }

            @NotNull
            public final List<Class<? extends Plugin>> getPlugins() {
                return this.plugins;
            }

            @NotNull
            public final String getStartEntryPoint() {
                return this.startEntryPoint;
            }
        }

        public /* synthetic */ MobileOrderDiningMenuEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderDiningMenuEvents() {
        }
    }

    @Inject
    public MobileOrderDiningMenuHybridViewModel(@NotNull UrlBuilder urlBuilder, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(urlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.urlBuilder = urlBuilder;
        this.copyProvider = mobileOrderCopyProvider;
        this.diningMenuEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    private final HybridWebConfig createHybridWebConfig(String facilityId) {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId(ENTRY_POINT_WEB_DINING_MENU);
        entryPointsConfig.setStartUrl(this.urlBuilder.buildFacilityWebDiningMenuUrl(facilityId));
        hybridWebConfig.setEntryPoints(CollectionsKt.listOf(entryPointsConfig));
        return hybridWebConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onLoadUrlError$lambda$0(MobileOrderDiningMenuHybridViewModel mobileOrderDiningMenuHybridViewModel) {
        String str = mobileOrderDiningMenuHybridViewModel.facilityId;
        if (str != null) {
            mobileOrderDiningMenuHybridViewModel.initWebDiningScreen(str);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final m0<MobileOrderDiningMenuEvents> getDiningMenuEvents() {
        return this.diningMenuEventsMutableLiveData;
    }

    public final void initWebDiningScreen(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.facilityId = facilityId;
        this.diningMenuEventsMutableLiveData.postValue(new MobileOrderDiningMenuEvents.ShowWebDiningMenu(this.copyProvider.getDiningMenuTitle(), ENTRY_POINT_WEB_DINING_MENU, createHybridWebConfig(facilityId), CollectionsKt.listOf(new Class[]{WebAnalyticsPlugin.class, WebViewLifecyclePlugin.class})));
    }

    public final void onLoadUrlError() {
        this.diningMenuEventsMutableLiveData.postValue(new MobileOrderDiningMenuEvents.LoadUrlError(new e(y.n(this.copyProvider.getFreezeAtwErrorIcon(), this.copyProvider.getMediaStoryErrorIcon()), xp.a.o(), 0L, i0.b.k(), this.copyProvider.getErrorLoadingDiningMenuTitle(), 0L, 0L, this.copyProvider.getErrorLoadingDiningMenuMessage(), xp.a.C(), 0L, this.copyProvider.getErrorLoadingDiningMenuCta(), false, new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.d
            public final Object invoke() {
                return MobileOrderDiningMenuHybridViewModel.onLoadUrlError$lambda$0(this.a);
            }
        }, 2660, (DefaultConstructorMarker) null)));
    }
}

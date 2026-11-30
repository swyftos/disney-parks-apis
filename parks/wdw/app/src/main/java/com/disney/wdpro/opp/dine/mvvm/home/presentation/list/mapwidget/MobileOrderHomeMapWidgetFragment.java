package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.facilityui.maps.f;
import com.disney.wdpro.facilityui.maps.provider.h;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.facilityui.maps.s;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.di.MobileOrderHomeMapWidgetSubComponent;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 72\u00020\u0001:\u000287B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003J#\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R(\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00106\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment;", "Lcom/disney/wdpro/facilityui/maps/f;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel$MobileOrderHomeMapWidgetEvents;", "event", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleMapWidgetEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel$MobileOrderHomeMapWidgetEvents;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "recenterMap", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lcom/disney/wdpro/facilityui/maps/provider/h;", "mapProvider", "Lcom/disney/wdpro/facilityui/maps/s;", "getMapLocationChangeListener", "(Lcom/disney/wdpro/facilityui/maps/r;Lcom/disney/wdpro/facilityui/maps/provider/h;)Lcom/disney/wdpro/facilityui/maps/s;", "Lcom/disney/wdpro/facilityui/maps/a$a;", "mapDisplayMode", "()Lcom/disney/wdpro/facilityui/maps/a$a;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "shouldBeVisibleOnReload", "()Z", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/di/MobileOrderHomeMapWidgetSubComponent;", "subComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/di/MobileOrderHomeMapWidgetSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetViewModel;", "viewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeMapWidgetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMapWidgetFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n*L\n1#1,103:1\n65#2,2:104\n50#2:106\n67#2:107\n34#2,3:108\n37#2:112\n34#3:111\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMapWidgetFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment\n*L\n55#1:104,2\n55#1:106\n55#1:107\n36#1:108,3\n36#1:112\n36#1:111\n*E\n"})
public final class MobileOrderHomeMapWidgetFragment extends f {

    @Nullable
    private Listener listener;

    @Nullable
    private MobileOrderHomeMapWidgetSubComponent subComponent;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.a
        public final Object invoke() {
            return MobileOrderHomeMapWidgetFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderHomeMapWidgetViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "newInstance", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MobileOrderHomeMapWidgetFragment newInstance() {
            return new MobileOrderHomeMapWidgetFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMobileOrderHomeMapWidgetFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/di/MobileOrderHomeMapWidgetSubComponent;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderHomeMapWidgetSubComponent getMobileOrderHomeMapWidgetFragmentSubComponent();
    }

    private final MobileOrderHomeMapWidgetViewModel getViewModel() {
        return (MobileOrderHomeMapWidgetViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleMapWidgetEvents(MobileOrderHomeMapWidgetViewModel.MobileOrderHomeMapWidgetEvents event) {
        if (event instanceof MobileOrderHomeMapWidgetViewModel.MobileOrderHomeMapWidgetEvents.RecenterMap) {
            recenterToGuestLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderHomeMapWidgetViewModel viewModel_delegate$lambda$0(MobileOrderHomeMapWidgetFragment mobileOrderHomeMapWidgetFragment) {
        return (MobileOrderHomeMapWidgetViewModel) v1.d(mobileOrderHomeMapWidgetFragment, mobileOrderHomeMapWidgetFragment.getViewModelFactory()).a(MobileOrderHomeMapWidgetViewModel.class);
    }

    @NotNull
    protected s getMapLocationChangeListener(@Nullable r mapConfiguration, @Nullable h mapProvider) {
        return new s(mapConfiguration, mapProvider) { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetFragment.getMapLocationChangeListener.1
        };
    }

    @NotNull
    public final k<MobileOrderHomeMapWidgetViewModel> getViewModelFactory() {
        k<MobileOrderHomeMapWidgetViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public /* bridge */ /* synthetic */ boolean isLiveMapDisplaying() {
        return super/*com.disney.wdpro.facilityui.maps.a*/.isLiveMapDisplaying();
    }

    public /* bridge */ /* synthetic */ boolean isMapProviderConfigInvalid() {
        return super/*com.disney.wdpro.facilityui.maps.a*/.isMapProviderConfigInvalid();
    }

    @NotNull
    public com.disney.wdpro.facilityui.maps.a.a mapDisplayMode() {
        return com.disney.wdpro.facilityui.maps.a.a.MINI_MAP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*com.disney.wdpro.commons.f*/.onAttach(context);
        com.google.common.base.s.F(context instanceof Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderHomeMapWidgetSubComponent mobileOrderHomeMapWidgetFragmentSubComponent = listener != null ? listener.getMobileOrderHomeMapWidgetFragmentSubComponent() : null;
        this.subComponent = mobileOrderHomeMapWidgetFragmentSubComponent;
        if (mobileOrderHomeMapWidgetFragmentSubComponent != null) {
            mobileOrderHomeMapWidgetFragmentSubComponent.inject(this);
        }
    }

    public void onResume() {
        super.onResume();
        recenterMap();
        ViewExtensionKt.setAsGone(getLocateMeButton());
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m0<MobileOrderHomeMapWidgetViewModel.MobileOrderHomeMapWidgetEvents> mapWidgetEvents = getViewModel().getMapWidgetEvents();
        ViewModelExtKt.a(this, mapWidgetEvents);
        mapWidgetEvents.observe(this, new MobileOrderHomeMapWidgetFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderHomeMapWidgetViewModel.MobileOrderHomeMapWidgetEvents, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m177invoke((MobileOrderHomeMapWidgetViewModel.MobileOrderHomeMapWidgetEvents) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m177invoke(MobileOrderHomeMapWidgetViewModel.MobileOrderHomeMapWidgetEvents mobileOrderHomeMapWidgetEvents) {
                this.$receiver$inlined.handleMapWidgetEvents(mobileOrderHomeMapWidgetEvents);
            }
        }));
    }

    public final void recenterMap() {
        if (this.viewModelFactory != null) {
            getViewModel().recenterMap();
        }
    }

    public /* bridge */ /* synthetic */ void reloadMapIfMapProviderConfigIsInvalid(FragmentManager fragmentManager, Fragment fragment) {
        super/*com.disney.wdpro.facilityui.maps.a*/.reloadMapIfMapProviderConfigIsInvalid(fragmentManager, fragment);
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderHomeMapWidgetViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    public boolean shouldBeVisibleOnReload() {
        return true;
    }

    public /* bridge */ /* synthetic */ boolean shouldDisplayLiveMap() {
        return super/*com.disney.wdpro.facilityui.maps.a*/.shouldDisplayLiveMap();
    }
}

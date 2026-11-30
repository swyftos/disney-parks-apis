package com.disney.wdpro.ma.orion.hub;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.google.ar.core.ImageMetadata;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u00198F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u00198F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "state", "", "setToolbarState$orion_hub_release", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;)V", "setToolbarState", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "tabType", "setTabSelected$orion_hub_release", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;)V", "setTabSelected", "", "offset", "setAppBarPositionOffset$orion_hub_release", "(I)V", "setAppBarPositionOffset", "Landroidx/lifecycle/r0;", "_toolbarStateLiveData", "Landroidx/lifecycle/r0;", "_tabSelectedLiveData", "_appBarPositionLiveData", "Landroidx/lifecycle/m0;", "getToolbarStateLiveData", "()Landroidx/lifecycle/m0;", "toolbarStateLiveData", "getTabSelectedLiveData", "tabSelectedLiveData", "getAppBarPositionOffsetLiveData", "appBarPositionOffsetLiveData", "OrionHubToolbarState", "orion-hub_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public final class OrionHubViewModel extends r1 {
    private final r0<OrionHubToolbarState> _toolbarStateLiveData = new r0<>();
    private final r0<OrionHubTabType> _tabSelectedLiveData = new r0<>();
    private final r0<Integer> _appBarPositionLiveData = new r0<>();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "", "<init>", "()V", "Collapsed", "Changing", "Expanded", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState$Changing;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState$Collapsed;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState$Expanded;", "orion-hub_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static abstract class OrionHubToolbarState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState$Changing;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "<init>", "()V", "orion-hub_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
        public static final class Changing extends OrionHubToolbarState {
            public static final Changing INSTANCE = new Changing();

            private Changing() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState$Collapsed;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "<init>", "()V", "orion-hub_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
        public static final class Collapsed extends OrionHubToolbarState {
            public static final Collapsed INSTANCE = new Collapsed();

            private Collapsed() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState$Expanded;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "<init>", "()V", "orion-hub_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
        public static final class Expanded extends OrionHubToolbarState {
            public static final Expanded INSTANCE = new Expanded();

            private Expanded() {
                super(null);
            }
        }

        public /* synthetic */ OrionHubToolbarState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrionHubToolbarState() {
        }
    }

    @Inject
    public OrionHubViewModel() {
    }

    public final m0<Integer> getAppBarPositionOffsetLiveData() {
        return this._appBarPositionLiveData;
    }

    public final m0<OrionHubTabType> getTabSelectedLiveData() {
        return this._tabSelectedLiveData;
    }

    public final m0<OrionHubToolbarState> getToolbarStateLiveData() {
        return this._toolbarStateLiveData;
    }

    public final void setAppBarPositionOffset$orion_hub_release(int offset) {
        this._appBarPositionLiveData.setValue(Integer.valueOf(offset));
    }

    public final void setTabSelected$orion_hub_release(OrionHubTabType tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this._tabSelectedLiveData.setValue(tabType);
    }

    public final void setToolbarState$orion_hub_release(OrionHubToolbarState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._toolbarStateLiveData.setValue(state);
    }
}

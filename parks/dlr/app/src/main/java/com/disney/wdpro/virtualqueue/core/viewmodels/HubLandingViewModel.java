package com.disney.wdpro.virtualqueue.core.viewmodels;

import android.graphics.Color;
import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorNewRelicUtils;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.manager.event.GetQueuesEvent;
import com.disney.wdpro.virtualqueue.service.model.GetQueuesResponse;
import com.disney.wdpro.virtualqueue.service.model.Hub;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueStatus;
import com.disney.wdpro.virtualqueue.themer.VQImageUrlType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0013\u001a\n \u0012*\u0004\u0018\u00010\t0\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020'0*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", VirtualQueueConstants.SELECTED_HUB, "", "loadBackground", "(Lcom/disney/wdpro/virtualqueue/service/model/Hub;)V", "", VirtualQueueConstants.HUB_ID_PARAM, "loadSelectedHubQueues", "(Ljava/lang/String;)V", "loadHubDetails", "Landroid/os/Bundle;", "data", "onBackPressed", "(Landroid/os/Bundle;)V", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "setVqThemer", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HubLandingViewModel extends r1 {
    public static final int $stable = 8;
    private final String TAG = HubLandingViewModel.class.getSimpleName();

    @NotNull
    private final r0<UiState> _state = new r0<>();

    @Nullable
    private Hub selectedHub;

    @Inject
    public VirtualQueueManager virtualQueueManager;

    @Inject
    public VirtualQueueThemer vqThemer;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", "", "<init>", "()V", "LoadingQueue", "NavigateBack", "LoadQueuesSucceed", "Error", "OpenCompletionDeeplink", "DisplayHubDetails", "DisplayImageBackground", "DisplayGradientBackground", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$DisplayGradientBackground;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$DisplayHubDetails;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$DisplayImageBackground;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$Error;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$LoadQueuesSucceed;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$LoadingQueue;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$NavigateBack;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$OpenCompletionDeeplink;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$DisplayGradientBackground;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", "colors", "", "<init>", "([I)V", "getColors", "()[I", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayGradientBackground extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final int[] colors;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayGradientBackground(@NotNull int[] iArr) {
                super(null);
                Intrinsics.checkNotNullParameter(iArr, "colors");
                this.colors = iArr;
            }

            public static /* synthetic */ DisplayGradientBackground copy$default(DisplayGradientBackground displayGradientBackground, int[] iArr, int i, Object obj) {
                if ((i & 1) != 0) {
                    iArr = displayGradientBackground.colors;
                }
                return displayGradientBackground.copy(iArr);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int[] getColors() {
                return this.colors;
            }

            @NotNull
            public final DisplayGradientBackground copy(@NotNull int[] colors) {
                Intrinsics.checkNotNullParameter(colors, "colors");
                return new DisplayGradientBackground(colors);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DisplayGradientBackground) && Intrinsics.areEqual(this.colors, ((DisplayGradientBackground) other).colors);
            }

            @NotNull
            public final int[] getColors() {
                return this.colors;
            }

            public int hashCode() {
                return Arrays.hashCode(this.colors);
            }

            @NotNull
            public String toString() {
                return "DisplayGradientBackground(colors=" + Arrays.toString(this.colors) + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$DisplayHubDetails;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", "hub", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "description", "", "subParkLocation", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/Hub;Ljava/lang/String;Ljava/lang/String;)V", "getHub", "()Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "getDescription", "()Ljava/lang/String;", "getSubParkLocation", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayHubDetails extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final String description;

            @NotNull
            private final Hub hub;

            @NotNull
            private final String subParkLocation;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayHubDetails(@NotNull Hub hub, @NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(hub, "hub");
                Intrinsics.checkNotNullParameter(str, "description");
                Intrinsics.checkNotNullParameter(str2, "subParkLocation");
                this.hub = hub;
                this.description = str;
                this.subParkLocation = str2;
            }

            public static /* synthetic */ DisplayHubDetails copy$default(DisplayHubDetails displayHubDetails, Hub hub, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    hub = displayHubDetails.hub;
                }
                if ((i & 2) != 0) {
                    str = displayHubDetails.description;
                }
                if ((i & 4) != 0) {
                    str2 = displayHubDetails.subParkLocation;
                }
                return displayHubDetails.copy(hub, str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Hub getHub() {
                return this.hub;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getSubParkLocation() {
                return this.subParkLocation;
            }

            @NotNull
            public final DisplayHubDetails copy(@NotNull Hub hub, @NotNull String description, @NotNull String subParkLocation) {
                Intrinsics.checkNotNullParameter(hub, "hub");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(subParkLocation, "subParkLocation");
                return new DisplayHubDetails(hub, description, subParkLocation);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DisplayHubDetails)) {
                    return false;
                }
                DisplayHubDetails displayHubDetails = (DisplayHubDetails) other;
                return Intrinsics.areEqual(this.hub, displayHubDetails.hub) && Intrinsics.areEqual(this.description, displayHubDetails.description) && Intrinsics.areEqual(this.subParkLocation, displayHubDetails.subParkLocation);
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            public final Hub getHub() {
                return this.hub;
            }

            @NotNull
            public final String getSubParkLocation() {
                return this.subParkLocation;
            }

            public int hashCode() {
                return (((this.hub.hashCode() * 31) + this.description.hashCode()) * 31) + this.subParkLocation.hashCode();
            }

            @NotNull
            public String toString() {
                return "DisplayHubDetails(hub=" + this.hub + ", description=" + this.description + ", subParkLocation=" + this.subParkLocation + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$DisplayImageBackground;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", "imageUrl", "", "<init>", "(Ljava/lang/String;)V", "getImageUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayImageBackground extends UiState {
            public static final int $stable = 0;

            @NotNull
            private final String imageUrl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayImageBackground(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "imageUrl");
                this.imageUrl = str;
            }

            public static /* synthetic */ DisplayImageBackground copy$default(DisplayImageBackground displayImageBackground, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = displayImageBackground.imageUrl;
                }
                return displayImageBackground.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getImageUrl() {
                return this.imageUrl;
            }

            @NotNull
            public final DisplayImageBackground copy(@NotNull String imageUrl) {
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                return new DisplayImageBackground(imageUrl);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DisplayImageBackground) && Intrinsics.areEqual(this.imageUrl, ((DisplayImageBackground) other).imageUrl);
            }

            @NotNull
            public final String getImageUrl() {
                return this.imageUrl;
            }

            public int hashCode() {
                return this.imageUrl.hashCode();
            }

            @NotNull
            public String toString() {
                return "DisplayImageBackground(imageUrl=" + this.imageUrl + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$Error;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", CarLocatorNewRelicUtils.ERROR_TYPE, "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$ErrorType;", "<init>", "(Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$ErrorType;)V", "getErrorType", "()Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$ErrorType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UiState {
            public static final int $stable = 0;

            @NotNull
            private final PartyViewModel.ErrorType errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull PartyViewModel.ErrorType errorType) {
                super(null);
                Intrinsics.checkNotNullParameter(errorType, CarLocatorNewRelicUtils.ERROR_TYPE);
                this.errorType = errorType;
            }

            public static /* synthetic */ Error copy$default(Error error, PartyViewModel.ErrorType errorType, int i, Object obj) {
                if ((i & 1) != 0) {
                    errorType = error.errorType;
                }
                return error.copy(errorType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final PartyViewModel.ErrorType getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final Error copy(@NotNull PartyViewModel.ErrorType errorType) {
                Intrinsics.checkNotNullParameter(errorType, CarLocatorNewRelicUtils.ERROR_TYPE);
                return new Error(errorType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.errorType == ((Error) other).errorType;
            }

            @NotNull
            public final PartyViewModel.ErrorType getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                return this.errorType.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorType=" + this.errorType + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$LoadQueuesSucceed;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", "queuesLoaded", "", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "selectedHubContentId", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getQueuesLoaded", "()Ljava/util/List;", "setQueuesLoaded", "(Ljava/util/List;)V", "getSelectedHubContentId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LoadQueuesSucceed extends UiState {
            public static final int $stable = 8;

            @NotNull
            private List<Queue> queuesLoaded;

            @Nullable
            private final String selectedHubContentId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadQueuesSucceed(@NotNull List<Queue> list, @Nullable String str) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "queuesLoaded");
                this.queuesLoaded = list;
                this.selectedHubContentId = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LoadQueuesSucceed copy$default(LoadQueuesSucceed loadQueuesSucceed, List list, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = loadQueuesSucceed.queuesLoaded;
                }
                if ((i & 2) != 0) {
                    str = loadQueuesSucceed.selectedHubContentId;
                }
                return loadQueuesSucceed.copy(list, str);
            }

            @NotNull
            public final List<Queue> component1() {
                return this.queuesLoaded;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSelectedHubContentId() {
                return this.selectedHubContentId;
            }

            @NotNull
            public final LoadQueuesSucceed copy(@NotNull List<Queue> queuesLoaded, @Nullable String selectedHubContentId) {
                Intrinsics.checkNotNullParameter(queuesLoaded, "queuesLoaded");
                return new LoadQueuesSucceed(queuesLoaded, selectedHubContentId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadQueuesSucceed)) {
                    return false;
                }
                LoadQueuesSucceed loadQueuesSucceed = (LoadQueuesSucceed) other;
                return Intrinsics.areEqual(this.queuesLoaded, loadQueuesSucceed.queuesLoaded) && Intrinsics.areEqual(this.selectedHubContentId, loadQueuesSucceed.selectedHubContentId);
            }

            @NotNull
            public final List<Queue> getQueuesLoaded() {
                return this.queuesLoaded;
            }

            @Nullable
            public final String getSelectedHubContentId() {
                return this.selectedHubContentId;
            }

            public int hashCode() {
                int iHashCode = this.queuesLoaded.hashCode() * 31;
                String str = this.selectedHubContentId;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public final void setQueuesLoaded(@NotNull List<Queue> list) {
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                this.queuesLoaded = list;
            }

            @NotNull
            public String toString() {
                return "LoadQueuesSucceed(queuesLoaded=" + this.queuesLoaded + ", selectedHubContentId=" + this.selectedHubContentId + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$LoadingQueue;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", "<init>", "()V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoadingQueue extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final LoadingQueue INSTANCE = new LoadingQueue();

            private LoadingQueue() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$NavigateBack;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", "<init>", "()V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateBack extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateBack INSTANCE = new NavigateBack();

            private NavigateBack() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState$OpenCompletionDeeplink;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$UiState;", "deeplink", "", "<init>", "(Ljava/lang/String;)V", "getDeeplink", "()Ljava/lang/String;", "setDeeplink", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OpenCompletionDeeplink extends UiState {
            public static final int $stable = 8;

            @NotNull
            private String deeplink;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenCompletionDeeplink(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "deeplink");
                this.deeplink = str;
            }

            public static /* synthetic */ OpenCompletionDeeplink copy$default(OpenCompletionDeeplink openCompletionDeeplink, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openCompletionDeeplink.deeplink;
                }
                return openCompletionDeeplink.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDeeplink() {
                return this.deeplink;
            }

            @NotNull
            public final OpenCompletionDeeplink copy(@NotNull String deeplink) {
                Intrinsics.checkNotNullParameter(deeplink, "deeplink");
                return new OpenCompletionDeeplink(deeplink);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OpenCompletionDeeplink) && Intrinsics.areEqual(this.deeplink, ((OpenCompletionDeeplink) other).deeplink);
            }

            @NotNull
            public final String getDeeplink() {
                return this.deeplink;
            }

            public int hashCode() {
                return this.deeplink.hashCode();
            }

            public final void setDeeplink(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.deeplink = str;
            }

            @NotNull
            public String toString() {
                return "OpenCompletionDeeplink(deeplink=" + this.deeplink + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.viewmodels.HubLandingViewModel$loadBackground$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.viewmodels.HubLandingViewModel$loadBackground$1", f = "HubLandingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Hub $selectedHub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Hub hub, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$selectedHub = hub;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HubLandingViewModel.this.new AnonymousClass1(this.$selectedHub, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object displayImageBackground;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VirtualQueueThemer vqThemer = HubLandingViewModel.this.getVqThemer();
            VQImageUrlType vQImageUrlType = VQImageUrlType.HubBackgroundImageUrlData;
            String contentId = this.$selectedHub.getContentId();
            if (contentId == null) {
                contentId = "";
            }
            String imageUrl = vqThemer.getImageUrl(vQImageUrlType, contentId);
            r0 r0Var = HubLandingViewModel.this._state;
            if (imageUrl.length() == 0) {
                VirtualQueueThemer vqThemer2 = HubLandingViewModel.this.getVqThemer();
                VQStringType vQStringType = VQStringType.HubBgStartColor;
                String contentId2 = this.$selectedHub.getContentId();
                int color = Color.parseColor(VirtualQueueThemer.getString$default(vqThemer2, vQStringType, contentId2 == null ? "" : contentId2, false, 4, null));
                VirtualQueueThemer vqThemer3 = HubLandingViewModel.this.getVqThemer();
                VQStringType vQStringType2 = VQStringType.HubBgEndColor;
                String contentId3 = this.$selectedHub.getContentId();
                displayImageBackground = new UiState.DisplayGradientBackground(new int[]{color, Color.parseColor(VirtualQueueThemer.getString$default(vqThemer3, vQStringType2, contentId3 == null ? "" : contentId3, false, 4, null))});
            } else {
                displayImageBackground = new UiState.DisplayImageBackground(imageUrl);
            }
            r0Var.postValue(displayImageBackground);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.viewmodels.HubLandingViewModel$loadHubDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.viewmodels.HubLandingViewModel$loadHubDetails$1", f = "HubLandingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00661 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00661(Continuation<? super C00661> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HubLandingViewModel.this.new C00661(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String string$default;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Hub hub = HubLandingViewModel.this.selectedHub;
            if (hub != null) {
                HubLandingViewModel hubLandingViewModel = HubLandingViewModel.this;
                String description = hub.getDescription();
                if (description == null || description.length() == 0) {
                    VirtualQueueThemer vqThemer = hubLandingViewModel.getVqThemer();
                    VQStringType vQStringType = VQStringType.HubDescription;
                    String contentId = hub.getContentId();
                    string$default = VirtualQueueThemer.getString$default(vqThemer, vQStringType, contentId == null ? "" : contentId, false, 4, null);
                } else {
                    string$default = hub.getDescription();
                }
                VirtualQueueThemer vqThemer2 = hubLandingViewModel.getVqThemer();
                VQStringType vQStringType2 = VQStringType.HubSubPark;
                String contentId2 = hub.getContentId();
                if (contentId2 == null) {
                    contentId2 = "";
                }
                hubLandingViewModel._state.setValue(new UiState.DisplayHubDetails(hub, string$default, VirtualQueueThemer.getString$default(vqThemer2, vQStringType2, contentId2, false, 4, null)));
                hubLandingViewModel.loadBackground(hub);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.viewmodels.HubLandingViewModel$loadSelectedHubQueues$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.viewmodels.HubLandingViewModel$loadSelectedHubQueues$1", f = "HubLandingViewModel.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @Instrumented
    @SourceDebugExtension({"SMAP\nHubLandingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubLandingViewModel.kt\ncom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$loadSelectedHubQueues$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n230#2,2:128\n230#2,2:130\n774#2:132\n865#2,2:133\n*S KotlinDebug\n*F\n+ 1 HubLandingViewModel.kt\ncom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel$loadSelectedHubQueues$1\n*L\n64#1:128,2\n66#1:130,2\n72#1:132\n72#1:133,2\n*E\n"})
    static final class C00671 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hubId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00671(String str, Continuation<? super C00671> continuation) {
            super(2, continuation);
            this.$hubId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HubLandingViewModel.this.new C00671(this.$hubId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object next;
            Hub hub;
            Hub hub2;
            Hub hub3;
            List<String> listEmptyList;
            Object next2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    VirtualQueueManager virtualQueueManager = HubLandingViewModel.this.getVirtualQueueManager();
                    this.label = 1;
                    obj = virtualQueueManager.getAllQueues(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                GetQueuesEvent getQueuesEvent = (GetQueuesEvent) obj;
                GetQueuesResponse getQueuesResponse = (GetQueuesResponse) getQueuesEvent.getPayload();
                List<Hub> hubs = getQueuesResponse.getHubs();
                HubLandingViewModel hubLandingViewModel = HubLandingViewModel.this;
                String str = this.$hubId;
                if (str.length() > 0) {
                    Iterator<T> it = hubs.iterator();
                    do {
                        if (!it.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        next2 = it.next();
                    } while (!Intrinsics.areEqual(str, ((Hub) next2).getId()));
                    hub3 = (Hub) next2;
                } else {
                    Iterator<T> it2 = hubs.iterator();
                    do {
                        if (!it2.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        next = it2.next();
                        hub = (Hub) next;
                        hub2 = hubLandingViewModel.selectedHub;
                    } while (!Intrinsics.areEqual(hub2 != null ? hub2.getId() : null, hub.getId()));
                    hub3 = (Hub) next;
                }
                hubLandingViewModel.selectedHub = hub3;
                ArrayList arrayList = new ArrayList();
                if (getQueuesEvent.isSuccess() && getQueuesResponse.getResponseStatus() == QueueStatus.OK) {
                    Hub hub4 = HubLandingViewModel.this.selectedHub;
                    if (hub4 == null || (listEmptyList = hub4.getQueues()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    for (String str2 : listEmptyList) {
                        List<Queue> queues = getQueuesResponse.getQueues();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : queues) {
                            if (Intrinsics.areEqual(str2, ((Queue) obj2).getQueueId())) {
                                arrayList2.add(obj2);
                            }
                        }
                        CollectionsKt.addAll(arrayList, arrayList2);
                    }
                    r0 r0Var = HubLandingViewModel.this._state;
                    Hub hub5 = HubLandingViewModel.this.selectedHub;
                    r0Var.setValue(new UiState.LoadQueuesSucceed(arrayList, hub5 != null ? hub5.getContentId() : null));
                } else {
                    HubLandingViewModel.this._state.setValue(new UiState.Error(PartyViewModel.ErrorType.GENERIC));
                }
            } catch (Exception e) {
                LogInstrumentation.d(HubLandingViewModel.this.getTAG(), e.toString());
                HubLandingViewModel.this._state.setValue(new UiState.Error(PartyViewModel.ErrorType.GENERIC));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public HubLandingViewModel() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadBackground(Hub selectedHub) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(selectedHub, null), 3, (Object) null);
    }

    public static /* synthetic */ void loadSelectedHubQueues$default(HubLandingViewModel hubLandingViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        hubLandingViewModel.loadSelectedHubQueues(str);
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @NotNull
    public final VirtualQueueManager getVirtualQueueManager() {
        VirtualQueueManager virtualQueueManager = this.virtualQueueManager;
        if (virtualQueueManager != null) {
            return virtualQueueManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueManager");
        return null;
    }

    @NotNull
    public final VirtualQueueThemer getVqThemer() {
        VirtualQueueThemer virtualQueueThemer = this.vqThemer;
        if (virtualQueueThemer != null) {
            return virtualQueueThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqThemer");
        return null;
    }

    public final void loadHubDetails() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00661(null), 3, (Object) null);
    }

    public final void loadSelectedHubQueues(@NotNull String hubId) {
        Intrinsics.checkNotNullParameter(hubId, VirtualQueueConstants.HUB_ID_PARAM);
        this._state.postValue(UiState.LoadingQueue.INSTANCE);
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00671(hubId, null), 3, (Object) null);
    }

    public final void onBackPressed(@Nullable Bundle data) {
        String string;
        this._state.setValue(UiState.NavigateBack.INSTANCE);
        if (data == null || (string = data.getString("completionDeepLink")) == null) {
            return;
        }
        this._state.setValue(new UiState.OpenCompletionDeeplink(string));
    }

    public final void setVirtualQueueManager(@NotNull VirtualQueueManager virtualQueueManager) {
        Intrinsics.checkNotNullParameter(virtualQueueManager, "<set-?>");
        this.virtualQueueManager = virtualQueueManager;
    }

    public final void setVqThemer(@NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "<set-?>");
        this.vqThemer = virtualQueueThemer;
    }
}

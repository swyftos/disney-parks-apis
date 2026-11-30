package com.disney.wdpro.ma.detail.ui.cancel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLoader;
import com.disney.wdpro.ma.detail.domain.repositories.cancel.CancelEntitlementsRepository;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.factory.MAChoosePartyScreenFactory;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.manager.MACancelPartyManager;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuest;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuestUiModel;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00013BA\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016*\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u001f¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u001e\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\f0\u000bj\u0002`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u001a008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/factory/MAChoosePartyScreenFactory;", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/model/MAEntitlementPartyGuestUiModel;", "screenFactory", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/manager/MACancelPartyManager;", "partyManager", "Lcom/disney/wdpro/ma/detail/domain/repositories/cancel/CancelEntitlementsRepository;", "cancelEntitlementsRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "dynamicData", "<init>", "(Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/factory/MAChoosePartyScreenFactory;Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/manager/MACancelPartyManager;Lcom/disney/wdpro/ma/detail/domain/repositories/cancel/CancelEntitlementsRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "", "getLoaderMessage", "()Ljava/lang/String;", "", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/model/MAEntitlementPartyGuest;", "", "mapToUiModel", "(Ljava/util/Set;)Ljava/util/List;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyConfig;", "config", "", "initFlow", "(Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyConfig;)V", "guestId", "", "isSelected", "selectGuest", "(Ljava/lang/String;Z)V", "selectAll", "(Z)V", "cancelSelectedGuests", "()V", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/factory/MAChoosePartyScreenFactory;", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/manager/MACancelPartyManager;", "Lcom/disney/wdpro/ma/detail/domain/repositories/cancel/CancelEntitlementsRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMACancelPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MACancelPartyViewModel.kt\ncom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,131:1\n1586#2:132\n1661#2,3:133\n1586#2:136\n1661#2,3:137\n*S KotlinDebug\n*F\n+ 1 MACancelPartyViewModel.kt\ncom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel\n*L\n96#1:132\n96#1:133,3\n120#1:136\n120#1:137,3\n*E\n"})
public final class MACancelPartyViewModel extends r1 {

    @NotNull
    private final CancelEntitlementsRepository cancelEntitlementsRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @NotNull
    private final MACancelPartyManager partyManager;

    @NotNull
    private final MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel> screenFactory;

    @NotNull
    private final r0<UIState> stateLiveData;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0007\b\t\n\u000bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState;", "", "isCancelEnabled", "", "<init>", "(Z)V", "()Z", "Loading", "AllGuestsRetrieved", "GuestSelected", "SelectAllSelected", "CancelEntitlementsResult", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$CancelEntitlementsResult;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$SelectAllSelected;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static abstract class UIState {
        private final boolean isCancelEnabled;

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState;", "", "Lcom/disney/wdpro/commons/adapter/g;", "viewTypes", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$AllGuestsRetrieved;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", MADetailCMSLabelInfo.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getViewTypes", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final /* data */ class AllGuestsRetrieved extends UIState {

            @NotNull
            private final List<g> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestsRetrieved(@NotNull List<? extends g> list) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.viewTypes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestsRetrieved copy$default(AllGuestsRetrieved allGuestsRetrieved, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = allGuestsRetrieved.viewTypes;
                }
                return allGuestsRetrieved.copy(list);
            }

            @NotNull
            public final List<g> component1() {
                return this.viewTypes;
            }

            @NotNull
            public final AllGuestsRetrieved copy(@NotNull List<? extends g> viewTypes) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new AllGuestsRetrieved(viewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AllGuestsRetrieved) && Intrinsics.areEqual(this.viewTypes, ((AllGuestsRetrieved) other).viewTypes);
            }

            @NotNull
            public final List<g> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "AllGuestsRetrieved(viewTypes=" + this.viewTypes + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u0006\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState;", "", "Lcom/disney/wdpro/commons/adapter/g;", "viewTypes", "", "isCancelEnabled", "<init>", "(Ljava/util/List;Z)V", "component1", "()Ljava/util/List;", "component2", "()Z", "copy", "(Ljava/util/List;Z)Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$GuestSelected;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", MADetailCMSLabelInfo.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getViewTypes", "Z", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final /* data */ class GuestSelected extends UIState {
            private final boolean isCancelEnabled;

            @NotNull
            private final List<g> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestSelected(@NotNull List<? extends g> list, boolean z) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.viewTypes = list;
                this.isCancelEnabled = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestSelected copy$default(GuestSelected guestSelected, List list, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = guestSelected.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = guestSelected.isCancelEnabled;
                }
                return guestSelected.copy(list, z);
            }

            @NotNull
            public final List<g> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsCancelEnabled() {
                return this.isCancelEnabled;
            }

            @NotNull
            public final GuestSelected copy(@NotNull List<? extends g> viewTypes, boolean isCancelEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new GuestSelected(viewTypes, isCancelEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestSelected)) {
                    return false;
                }
                GuestSelected guestSelected = (GuestSelected) other;
                return Intrinsics.areEqual(this.viewTypes, guestSelected.viewTypes) && this.isCancelEnabled == guestSelected.isCancelEnabled;
            }

            @NotNull
            public final List<g> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isCancelEnabled);
            }

            @Override // com.disney.wdpro.ma.detail.ui.cancel.MACancelPartyViewModel.UIState
            /* JADX INFO: renamed from: isCancelEnabled */
            public boolean getIsCancelEnabled() {
                return this.isCancelEnabled;
            }

            @NotNull
            public String toString() {
                return "GuestSelected(viewTypes=" + this.viewTypes + ", isCancelEnabled=" + this.isCancelEnabled + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState;", "message", "", "isTranslucent", "", "<init>", "(Ljava/lang/String;Z)V", "getMessage", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final /* data */ class Loading extends UIState {
            private final boolean isTranslucent;

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull String str, boolean z) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
                this.isTranslucent = z;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = loading.message;
                }
                if ((i & 2) != 0) {
                    z = loading.isTranslucent;
                }
                return loading.copy(str, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsTranslucent() {
                return this.isTranslucent;
            }

            @NotNull
            public final Loading copy(@NotNull String message, boolean isTranslucent) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Loading(message, isTranslucent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                Loading loading = (Loading) other;
                return Intrinsics.areEqual(this.message, loading.message) && this.isTranslucent == loading.isTranslucent;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return (this.message.hashCode() * 31) + Boolean.hashCode(this.isTranslucent);
            }

            public final boolean isTranslucent() {
                return this.isTranslucent;
            }

            @NotNull
            public String toString() {
                return "Loading(message=" + this.message + ", isTranslucent=" + this.isTranslucent + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u0006\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$SelectAllSelected;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState;", "", "Lcom/disney/wdpro/commons/adapter/g;", "viewTypes", "", "isCancelEnabled", "<init>", "(Ljava/util/List;Z)V", "component1", "()Ljava/util/List;", "component2", "()Z", "copy", "(Ljava/util/List;Z)Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$SelectAllSelected;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", MADetailCMSLabelInfo.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getViewTypes", "Z", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final /* data */ class SelectAllSelected extends UIState {
            private final boolean isCancelEnabled;

            @NotNull
            private final List<g> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectAllSelected(@NotNull List<? extends g> list, boolean z) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.viewTypes = list;
                this.isCancelEnabled = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectAllSelected copy$default(SelectAllSelected selectAllSelected, List list, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = selectAllSelected.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = selectAllSelected.isCancelEnabled;
                }
                return selectAllSelected.copy(list, z);
            }

            @NotNull
            public final List<g> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsCancelEnabled() {
                return this.isCancelEnabled;
            }

            @NotNull
            public final SelectAllSelected copy(@NotNull List<? extends g> viewTypes, boolean isCancelEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new SelectAllSelected(viewTypes, isCancelEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectAllSelected)) {
                    return false;
                }
                SelectAllSelected selectAllSelected = (SelectAllSelected) other;
                return Intrinsics.areEqual(this.viewTypes, selectAllSelected.viewTypes) && this.isCancelEnabled == selectAllSelected.isCancelEnabled;
            }

            @NotNull
            public final List<g> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isCancelEnabled);
            }

            @Override // com.disney.wdpro.ma.detail.ui.cancel.MACancelPartyViewModel.UIState
            /* JADX INFO: renamed from: isCancelEnabled */
            public boolean getIsCancelEnabled() {
                return this.isCancelEnabled;
            }

            @NotNull
            public String toString() {
                return "SelectAllSelected(viewTypes=" + this.viewTypes + ", isCancelEnabled=" + this.isCancelEnabled + ")";
            }
        }

        public /* synthetic */ UIState(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(z);
        }

        /* JADX INFO: renamed from: isCancelEnabled, reason: from getter */
        public boolean getIsCancelEnabled() {
            return this.isCancelEnabled;
        }

        private UIState(boolean z) {
            this.isCancelEnabled = z;
        }

        public /* synthetic */ UIState(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, null);
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState$CancelEntitlementsResult;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState;", "isSuccess", "", "entitlementIds", "", "", "isAnyPartyMemberUnselected", "<init>", "(ZLjava/util/List;Z)V", "()Z", "getEntitlementIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final /* data */ class CancelEntitlementsResult extends UIState {

            @NotNull
            private final List<String> entitlementIds;
            private final boolean isAnyPartyMemberUnselected;
            private final boolean isSuccess;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CancelEntitlementsResult(boolean z, @NotNull List<String> list, boolean z2) {
                super(false, 1, null);
                Intrinsics.checkNotNullParameter(list, "entitlementIds");
                this.isSuccess = z;
                this.entitlementIds = list;
                this.isAnyPartyMemberUnselected = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CancelEntitlementsResult copy$default(CancelEntitlementsResult cancelEntitlementsResult, boolean z, List list, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = cancelEntitlementsResult.isSuccess;
                }
                if ((i & 2) != 0) {
                    list = cancelEntitlementsResult.entitlementIds;
                }
                if ((i & 4) != 0) {
                    z2 = cancelEntitlementsResult.isAnyPartyMemberUnselected;
                }
                return cancelEntitlementsResult.copy(z, list, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsSuccess() {
                return this.isSuccess;
            }

            @NotNull
            public final List<String> component2() {
                return this.entitlementIds;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getIsAnyPartyMemberUnselected() {
                return this.isAnyPartyMemberUnselected;
            }

            @NotNull
            public final CancelEntitlementsResult copy(boolean isSuccess, @NotNull List<String> entitlementIds, boolean isAnyPartyMemberUnselected) {
                Intrinsics.checkNotNullParameter(entitlementIds, "entitlementIds");
                return new CancelEntitlementsResult(isSuccess, entitlementIds, isAnyPartyMemberUnselected);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CancelEntitlementsResult)) {
                    return false;
                }
                CancelEntitlementsResult cancelEntitlementsResult = (CancelEntitlementsResult) other;
                return this.isSuccess == cancelEntitlementsResult.isSuccess && Intrinsics.areEqual(this.entitlementIds, cancelEntitlementsResult.entitlementIds) && this.isAnyPartyMemberUnselected == cancelEntitlementsResult.isAnyPartyMemberUnselected;
            }

            @NotNull
            public final List<String> getEntitlementIds() {
                return this.entitlementIds;
            }

            public int hashCode() {
                return (((Boolean.hashCode(this.isSuccess) * 31) + this.entitlementIds.hashCode()) * 31) + Boolean.hashCode(this.isAnyPartyMemberUnselected);
            }

            public final boolean isAnyPartyMemberUnselected() {
                return this.isAnyPartyMemberUnselected;
            }

            public final boolean isSuccess() {
                return this.isSuccess;
            }

            @NotNull
            public String toString() {
                return "CancelEntitlementsResult(isSuccess=" + this.isSuccess + ", entitlementIds=" + this.entitlementIds + ", isAnyPartyMemberUnselected=" + this.isAnyPartyMemberUnselected + ")";
            }

            public /* synthetic */ CancelEntitlementsResult(boolean z, List list, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? false : z2);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.cancel.MACancelPartyViewModel$cancelSelectedGuests$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.cancel.MACancelPartyViewModel$cancelSelectedGuests$1", f = "MACancelPartyViewModel.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $entitlementIds;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$entitlementIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MACancelPartyViewModel.this.new AnonymousClass1(this.$entitlementIds, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            UIState.CancelEntitlementsResult cancelEntitlementsResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = MACancelPartyViewModel.this.stateLiveData;
                CancelEntitlementsRepository cancelEntitlementsRepository = MACancelPartyViewModel.this.cancelEntitlementsRepository;
                List<String> list = this.$entitlementIds;
                this.L$0 = r0Var2;
                this.label = 1;
                Object objCancelEntitlements = cancelEntitlementsRepository.cancelEntitlements(list, this);
                if (objCancelEntitlements == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = r0Var2;
                obj = objCancelEntitlements;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result.Failure failure = (Result) obj;
            if (failure instanceof Result.Success) {
                cancelEntitlementsResult = new UIState.CancelEntitlementsResult(true, this.$entitlementIds, !MACancelPartyViewModel.this.partyManager.getUnselectedParty().isEmpty());
            } else {
                if (!(failure instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                MACancelPartyViewModel.this.crashHelper.recordHandledException(failure.getException());
                cancelEntitlementsResult = new UIState.CancelEntitlementsResult(false, null, false, 6, null);
            }
            r0Var.setValue(cancelEntitlementsResult);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MACancelPartyViewModel(@NotNull MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel> mAChoosePartyScreenFactory, @NotNull MACancelPartyManager mACancelPartyManager, @NotNull CancelEntitlementsRepository cancelEntitlementsRepository, @NotNull o oVar, @NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(mAChoosePartyScreenFactory, "screenFactory");
        Intrinsics.checkNotNullParameter(mACancelPartyManager, "partyManager");
        Intrinsics.checkNotNullParameter(cancelEntitlementsRepository, "cancelEntitlementsRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.screenFactory = mAChoosePartyScreenFactory;
        this.partyManager = mACancelPartyManager;
        this.cancelEntitlementsRepository = cancelEntitlementsRepository;
        this.crashHelper = oVar;
        this.dynamicData = magicAccessDynamicData;
        this.stateLiveData = new r0<>();
    }

    private final String getLoaderMessage() {
        MADetailCMSCommon common;
        MADetailCMSLoader loader;
        String text;
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
        return (mADetailCMSDocument == null || (common = mADetailCMSDocument.getCommon()) == null || (loader = common.getLoader()) == null || (text = loader.getText()) == null) ? "Loading" : text;
    }

    private final List<MAEntitlementPartyGuestUiModel> mapToUiModel(Set<MAEntitlementPartyGuest> set) {
        Set<MAEntitlementPartyGuest> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
        for (MAEntitlementPartyGuest mAEntitlementPartyGuest : set2) {
            arrayList.add(new MAEntitlementPartyGuestUiModel(mAEntitlementPartyGuest.getGuestId(), mAEntitlementPartyGuest.getEntitlementId(), mAEntitlementPartyGuest.getAvatar(), mAEntitlementPartyGuest.getDisplayedText(), false, mAEntitlementPartyGuest.isAccountHolder(), mAEntitlementPartyGuest.getCastGuestPassNumber()));
        }
        return arrayList;
    }

    public final void cancelSelectedGuests() {
        this.stateLiveData.setValue(new UIState.Loading(getLoaderMessage(), true));
        Set<MAEntitlementPartyGuestUiModel> selectedParty = this.partyManager.getSelectedParty();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedParty, 10));
        Iterator<T> it = selectedParty.iterator();
        while (it.hasNext()) {
            arrayList.add(((MAEntitlementPartyGuestUiModel) it.next()).getEntitlementId());
        }
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(arrayList, null), 3, (Object) null);
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull MACancelPartyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.partyManager.initPartyManager(mapToUiModel(config.getAllGuests()));
        this.stateLiveData.setValue(new UIState.AllGuestsRetrieved(MAChoosePartyScreenFactory.create$default(this.screenFactory, null, this.partyManager.getUnselectedParty(), 1, null)));
    }

    public final void selectAll(boolean isSelected) {
        this.partyManager.setAllPartyMembers(isSelected);
        boolean zHasSelectedGuests = this.partyManager.hasSelectedGuests();
        this.stateLiveData.setValue(new UIState.SelectAllSelected(this.screenFactory.create(this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty()), zHasSelectedGuests));
    }

    public final void selectGuest(@NotNull String guestId, boolean isSelected) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        this.partyManager.selectGuest(guestId, isSelected);
        boolean zHasSelectedGuests = this.partyManager.hasSelectedGuests();
        this.stateLiveData.setValue(new UIState.GuestSelected(this.screenFactory.create(this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty()), zHasSelectedGuests));
    }
}

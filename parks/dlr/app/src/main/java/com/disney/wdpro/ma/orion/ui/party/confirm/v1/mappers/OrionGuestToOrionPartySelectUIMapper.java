package com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party.OrionGeniePlusV2PartySelectionScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyNotEligibleGuestTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0003234B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0018J'\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\u001a*\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\u001e\u001a\u00020\u001a*\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010 J\u001b\u0010\"\u001a\u00020\u001a*\u00020!2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010\"\u001a\u00020\u001a*\u00020!2\u0006\u0010\u0012\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010$J1\u0010+\u001a\b\u0012\u0004\u0012\u00020*0%2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J1\u0010+\u001a\b\u0012\u0004\u0012\u00020*0%2\u0006\u0010\u0012\u001a\u00020\u00162\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyNotEligibleGuestTextReplacementHelper;", "textReplacementHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;", "nameFormatter", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "screenConfig", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyNotEligibleGuestTextReplacementHelper;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "toOrionAdmissionType", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;)Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "toOrionEligibilityState", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "admissionType", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$Eligible;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "toEligibleGuestMessage", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$Eligible;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$NotEligible;", "toNotEligibleMessage", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$NotEligible;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$NotEligible;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "getNotEligibleDescription", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "input", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;", "selectionState", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;)Ljava/util/List;", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyNotEligibleGuestTextReplacementHelper;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "OrionSelectionState", "UnknownIneligibleReasonException", "DisplayEligibleAfterIsMissingException", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestToOrionPartySelectUIMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestToOrionPartySelectUIMapper.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1563#2:170\n1634#2,3:171\n1563#2:174\n1634#2,3:175\n1#3:178\n*S KotlinDebug\n*F\n+ 1 OrionGuestToOrionPartySelectUIMapper.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper\n*L\n45#1:170\n45#1:171,3\n64#1:174\n64#1:175,3\n*E\n"})
public final class OrionGuestToOrionPartySelectUIMapper {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionPartyGuestNameFormatter nameFormatter;

    @NotNull
    private final OrionPartyScreenConfig screenConfig;

    @NotNull
    private final OrionPartyNotEligibleGuestTextReplacementHelper textReplacementHelper;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$DisplayEligibleAfterIsMissingException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class DisplayEligibleAfterIsMissingException extends RuntimeException {
        public DisplayEligibleAfterIsMissingException() {
            super("Too Early displayEligibleAfter is Null");
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;", "", "<init>", "()V", "isGuestSelected", "", "isAccountHolder", "guestId", "", "AllGuestSelected", "NoGuestsSelected", "OnlyAccountHolderSelected", "PreSelectedGuestsSelected", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState$AllGuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState$NoGuestsSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState$OnlyAccountHolderSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState$PreSelectedGuestsSelected;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionSelectionState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState$AllGuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AllGuestSelected extends OrionSelectionState {
            public static final int $stable = 0;

            @NotNull
            public static final AllGuestSelected INSTANCE = new AllGuestSelected();

            private AllGuestSelected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState$NoGuestsSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoGuestsSelected extends OrionSelectionState {
            public static final int $stable = 0;

            @NotNull
            public static final NoGuestsSelected INSTANCE = new NoGuestsSelected();

            private NoGuestsSelected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState$OnlyAccountHolderSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnlyAccountHolderSelected extends OrionSelectionState {
            public static final int $stable = 0;

            @NotNull
            public static final OnlyAccountHolderSelected INSTANCE = new OnlyAccountHolderSelected();

            private OnlyAccountHolderSelected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState$PreSelectedGuestsSelected;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;", OrionDeepLinkConstants.GUEST_IDS_KEY, "", "", "<init>", "(Ljava/util/List;)V", "getGuestIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PreSelectedGuestsSelected extends OrionSelectionState {
            public static final int $stable = 8;

            @NotNull
            private final List<String> guestIds;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PreSelectedGuestsSelected(@NotNull List<String> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.GUEST_IDS_KEY);
                this.guestIds = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PreSelectedGuestsSelected copy$default(PreSelectedGuestsSelected preSelectedGuestsSelected, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = preSelectedGuestsSelected.guestIds;
                }
                return preSelectedGuestsSelected.copy(list);
            }

            @NotNull
            public final List<String> component1() {
                return this.guestIds;
            }

            @NotNull
            public final PreSelectedGuestsSelected copy(@NotNull List<String> guestIds) {
                Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
                return new PreSelectedGuestsSelected(guestIds);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PreSelectedGuestsSelected) && Intrinsics.areEqual(this.guestIds, ((PreSelectedGuestsSelected) other).guestIds);
            }

            @NotNull
            public final List<String> getGuestIds() {
                return this.guestIds;
            }

            public int hashCode() {
                return this.guestIds.hashCode();
            }

            @NotNull
            public String toString() {
                return "PreSelectedGuestsSelected(guestIds=" + this.guestIds + ")";
            }
        }

        public /* synthetic */ OrionSelectionState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean isGuestSelected(boolean isAccountHolder, @NotNull String guestId) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(guestId, "guestId");
            if (Intrinsics.areEqual(this, AllGuestSelected.INSTANCE)) {
                return true;
            }
            if (Intrinsics.areEqual(this, NoGuestsSelected.INSTANCE)) {
                return false;
            }
            if (Intrinsics.areEqual(this, OnlyAccountHolderSelected.INSTANCE)) {
                return isAccountHolder;
            }
            if (this instanceof PreSelectedGuestsSelected) {
                return ((PreSelectedGuestsSelected) this).getGuestIds().contains(guestId);
            }
            throw new NoWhenBranchMatchedException();
        }

        private OrionSelectionState() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$UnknownIneligibleReasonException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class UnknownIneligibleReasonException extends RuntimeException {

        @NotNull
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownIneligibleReasonException(@NotNull String str) {
            super(str + " is missing in the cms");
            Intrinsics.checkNotNullParameter(str, "name");
            this.name = str;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionGuestModel.AdmissionType.values().length];
            try {
                iArr[OrionGuestModel.AdmissionType.SPECIAL_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionGuestModel.AdmissionType.TICKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionGuestModel.AdmissionType.PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionGuestToOrionPartySelectUIMapper(@NotNull OrionPartyNotEligibleGuestTextReplacementHelper orionPartyNotEligibleGuestTextReplacementHelper, @NotNull o oVar, @NotNull OrionPartyGuestNameFormatter orionPartyGuestNameFormatter, @NotNull OrionPartyScreenConfig orionPartyScreenConfig) {
        Intrinsics.checkNotNullParameter(orionPartyNotEligibleGuestTextReplacementHelper, "textReplacementHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionPartyGuestNameFormatter, "nameFormatter");
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "screenConfig");
        this.textReplacementHelper = orionPartyNotEligibleGuestTextReplacementHelper;
        this.crashHelper = oVar;
        this.nameFormatter = orionPartyGuestNameFormatter;
        this.screenConfig = orionPartyScreenConfig;
    }

    private final TextWithAccessibility getNotEligibleDescription(String str, OrionPartySelectionScreenContent orionPartySelectionScreenContent) {
        Object orionIneligibleReason = orionPartySelectionScreenContent.getIneligibleReasons().get(str);
        if (orionIneligibleReason == null) {
            this.crashHelper.recordHandledException(new UnknownIneligibleReasonException(str));
            orionIneligibleReason = new OrionPartySelectionScreenContent.OrionIneligibleReason(new TextWithAccessibility("Unknown Conflict", (String) null, 2, (DefaultConstructorMarker) null));
        }
        return ((OrionPartySelectionScreenContent.OrionIneligibleReason) orionIneligibleReason).getDescription();
    }

    private final TextWithAccessibility toEligibleGuestMessage(OrionGuestModel.GuestEligibilityState.Eligible eligible, OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, OrionAdmissionType orionAdmissionType) {
        OrionGeniePlusV2PartySelectionScreenContent.OrionV2AdmissionType orionV2AdmissionType = (OrionGeniePlusV2PartySelectionScreenContent.OrionV2AdmissionType) orionGeniePlusV2PartySelectionScreenContent.getAdmissionTypes().get(orionAdmissionType != null ? orionAdmissionType.toString() : null);
        String message = orionV2AdmissionType != null ? orionV2AdmissionType.getMessage() : null;
        if (message != null) {
            return new TextWithAccessibility(message, (String) null, 2, (DefaultConstructorMarker) null);
        }
        return null;
    }

    private final TextWithAccessibility toNotEligibleMessage(OrionGuestModel.GuestEligibilityState.NotEligible notEligible, OrionPartySelectionScreenContent orionPartySelectionScreenContent) {
        if (!Intrinsics.areEqual(notEligible.getReason(), "TOO_EARLY")) {
            return getNotEligibleDescription(notEligible.getReason(), orionPartySelectionScreenContent);
        }
        TextWithAccessibility notEligibleDescription = getNotEligibleDescription(notEligible.getReason(), orionPartySelectionScreenContent);
        String additionalReasonInfo = notEligible.getAdditionalReasonInfo();
        if (additionalReasonInfo == null) {
            this.crashHelper.recordHandledException(new DisplayEligibleAfterIsMissingException());
            additionalReasonInfo = "";
        }
        return this.textReplacementHelper.getTooEarlyNotEligibleGuestMessage(notEligibleDescription, additionalReasonInfo);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionAdmissionType toOrionAdmissionType(OrionGuestModel.AdmissionType admissionType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[admissionType.ordinal()];
        if (i == 1) {
            return OrionAdmissionType.SPECIAL_EVENT;
        }
        if (i == 2) {
            return OrionAdmissionType.TICKET;
        }
        if (i == 3) {
            return OrionAdmissionType.PASS;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionPartyUIModel.OrionEligibilityState toOrionEligibilityState(OrionGuestModel.GuestEligibilityState guestEligibilityState, OrionPartySelectionScreenContent orionPartySelectionScreenContent) throws NoWhenBranchMatchedException {
        if (guestEligibilityState instanceof OrionGuestModel.GuestEligibilityState.Eligible) {
            return new OrionPartyUIModel.OrionEligibilityState.Eligible(null, 1, null);
        }
        if (!(guestEligibilityState instanceof OrionGuestModel.GuestEligibilityState.NotEligible)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionGuestModel.GuestEligibilityState.NotEligible notEligible = (OrionGuestModel.GuestEligibilityState.NotEligible) guestEligibilityState;
        return new OrionPartyUIModel.OrionEligibilityState.NotEligible(toNotEligibleMessage(notEligible, orionPartySelectionScreenContent), notEligible.getReason(), notEligible.getAdditionalReasonInfo());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<OrionPartySelectUIModel> map(@NotNull OrionPartySelectionScreenContent screenContent, @NotNull List<OrionGuestModel> input, @NotNull OrionSelectionState selectionState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        List<OrionGuestModel> list = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrionGuestModel orionGuestModel : list) {
            boolean zIsGuestSelected = selectionState.isGuestSelected(orionGuestModel.isAccountHolder(), orionGuestModel.getGuestId());
            boolean zIsAccountHolder = orionGuestModel.isAccountHolder();
            String guestId = orionGuestModel.getGuestId();
            MAAssetType guestAssetType = orionGuestModel.getGuestAssetType();
            String displayName = this.nameFormatter.formatDisplayName(orionGuestModel.getDisplayedText(), orionGuestModel.isAccountHolder(), this.screenConfig.getUsesAdmissionTypeIcons());
            boolean zIsCastIssuedPass = orionGuestModel.isCastIssuedPass();
            OrionGuestModel.AdmissionType admissionType = orionGuestModel.getAdmissionType();
            arrayList.add(new OrionPartySelectUIModel(zIsGuestSelected, zIsAccountHolder, guestId, guestAssetType, displayName, zIsCastIssuedPass, admissionType != null ? toOrionAdmissionType(admissionType) : null, toOrionEligibilityState(orionGuestModel.getEligibilityState(), screenContent), null, 256, null));
        }
        return arrayList;
    }

    private final TextWithAccessibility getNotEligibleDescription(String str, OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent) {
        Object orionSelectGuestV2IneligibleReason = orionGeniePlusV2PartySelectionScreenContent.getIneligibleReasons().get(str);
        if (orionSelectGuestV2IneligibleReason == null) {
            this.crashHelper.recordHandledException(new UnknownIneligibleReasonException(str));
            orionSelectGuestV2IneligibleReason = new OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestV2IneligibleReason(new TextWithAccessibility("Unknown Conflict", (String) null, 2, (DefaultConstructorMarker) null));
        }
        return ((OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestV2IneligibleReason) orionSelectGuestV2IneligibleReason).getDescription();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionPartyUIModel.OrionEligibilityState toOrionEligibilityState(OrionGuestModel.GuestEligibilityState guestEligibilityState, OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, OrionAdmissionType orionAdmissionType) throws NoWhenBranchMatchedException {
        if (guestEligibilityState instanceof OrionGuestModel.GuestEligibilityState.Eligible) {
            return new OrionPartyUIModel.OrionEligibilityState.Eligible(toEligibleGuestMessage((OrionGuestModel.GuestEligibilityState.Eligible) guestEligibilityState, orionGeniePlusV2PartySelectionScreenContent, orionAdmissionType));
        }
        if (guestEligibilityState instanceof OrionGuestModel.GuestEligibilityState.NotEligible) {
            OrionGuestModel.GuestEligibilityState.NotEligible notEligible = (OrionGuestModel.GuestEligibilityState.NotEligible) guestEligibilityState;
            return new OrionPartyUIModel.OrionEligibilityState.NotEligible(toNotEligibleMessage(notEligible, orionGeniePlusV2PartySelectionScreenContent), notEligible.getReason(), notEligible.getAdditionalReasonInfo());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final TextWithAccessibility toNotEligibleMessage(OrionGuestModel.GuestEligibilityState.NotEligible notEligible, OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent) {
        if (Intrinsics.areEqual(notEligible.getReason(), "TOO_EARLY")) {
            TextWithAccessibility notEligibleDescription = getNotEligibleDescription(notEligible.getReason(), orionGeniePlusV2PartySelectionScreenContent);
            String additionalReasonInfo = notEligible.getAdditionalReasonInfo();
            if (additionalReasonInfo == null) {
                this.crashHelper.recordHandledException(new DisplayEligibleAfterIsMissingException());
                additionalReasonInfo = "";
            }
            return this.textReplacementHelper.getTooEarlyNotEligibleGuestMessage(notEligibleDescription, additionalReasonInfo);
        }
        return getNotEligibleDescription(notEligible.getReason(), orionGeniePlusV2PartySelectionScreenContent);
    }

    @NotNull
    public final List<OrionPartySelectUIModel> map(@NotNull OrionGeniePlusV2PartySelectionScreenContent screenContent, @NotNull List<OrionGuestModel> input, @NotNull OrionSelectionState selectionState) {
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        List<OrionGuestModel> list = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrionGuestModel orionGuestModel : list) {
            OrionGuestModel.AdmissionType admissionType = orionGuestModel.getAdmissionType();
            OrionAdmissionType orionAdmissionType = admissionType != null ? toOrionAdmissionType(admissionType) : null;
            arrayList.add(new OrionPartySelectUIModel(selectionState.isGuestSelected(orionGuestModel.isAccountHolder(), orionGuestModel.getGuestId()), orionGuestModel.isAccountHolder(), orionGuestModel.getGuestId(), orionGuestModel.getGuestAssetType(), this.nameFormatter.formatDisplayName(orionGuestModel.getDisplayedText(), orionGuestModel.isAccountHolder(), this.screenConfig.getUsesAdmissionTypeIcons()), orionGuestModel.isCastIssuedPass(), orionAdmissionType, toOrionEligibilityState(orionGuestModel.getEligibilityState(), screenContent, orionAdmissionType), null, 256, null));
        }
        return arrayList;
    }
}

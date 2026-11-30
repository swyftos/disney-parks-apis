package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.mappers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyScreenContent;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyNotEligibleGuestTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00142\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001d¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper;", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyNotEligibleGuestTextReplacementHelper;", "textReplacementHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyNotEligibleGuestTextReplacementHelper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel$PartyIneligibleReasonInfo;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "getEligibilityStateFromIneligibleReason", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel$PartyIneligibleReasonInfo;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "toNotEligibleMessage", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel$PartyIneligibleReasonInfo;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "getNotEligibleDescription", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "input", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState;", "selectionState", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyNotEligibleGuestTextReplacementHelper;", "Lcom/disney/wdpro/analytics/o;", "OrionSelectionState", "UnknownIneligibleReasonException", "DisplayEligibleAfterIsMissingException", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestToOrionFlexModsPartySelectUIMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestToOrionFlexModsPartySelectUIMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1563#2:94\n1634#2,3:95\n*S KotlinDebug\n*F\n+ 1 OrionGuestToOrionFlexModsPartySelectUIMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper\n*L\n39#1:94\n39#1:95,3\n*E\n"})
public final class OrionGuestToOrionFlexModsPartySelectUIMapper {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionPartyNotEligibleGuestTextReplacementHelper textReplacementHelper;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$DisplayEligibleAfterIsMissingException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class DisplayEligibleAfterIsMissingException extends RuntimeException {
        public DisplayEligibleAfterIsMissingException() {
            super("Too Early displayEligibleAfter is Null");
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState;", "", "<init>", "()V", "isGuestSelected", "", "isAccountHolder", "guestId", "", "AllGuestSelected", "NoGuestsSelected", "OnlyAccountHolderSelected", "PreSelectedGuestsSelected", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState$AllGuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState$NoGuestsSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState$OnlyAccountHolderSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState$PreSelectedGuestsSelected;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionSelectionState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState$AllGuestSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AllGuestSelected extends OrionSelectionState {
            public static final int $stable = 0;

            @NotNull
            public static final AllGuestSelected INSTANCE = new AllGuestSelected();

            private AllGuestSelected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState$NoGuestsSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoGuestsSelected extends OrionSelectionState {
            public static final int $stable = 0;

            @NotNull
            public static final NoGuestsSelected INSTANCE = new NoGuestsSelected();

            private NoGuestsSelected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState$OnlyAccountHolderSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnlyAccountHolderSelected extends OrionSelectionState {
            public static final int $stable = 0;

            @NotNull
            public static final OnlyAccountHolderSelected INSTANCE = new OnlyAccountHolderSelected();

            private OnlyAccountHolderSelected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState$PreSelectedGuestsSelected;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$OrionSelectionState;", OrionDeepLinkConstants.GUEST_IDS_KEY, "", "", "<init>", "(Ljava/util/List;)V", "getGuestIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/mappers/OrionGuestToOrionFlexModsPartySelectUIMapper$UnknownIneligibleReasonException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Inject
    public OrionGuestToOrionFlexModsPartySelectUIMapper(@NotNull OrionPartyNotEligibleGuestTextReplacementHelper orionPartyNotEligibleGuestTextReplacementHelper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionPartyNotEligibleGuestTextReplacementHelper, "textReplacementHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.textReplacementHelper = orionPartyNotEligibleGuestTextReplacementHelper;
        this.crashHelper = oVar;
    }

    private final OrionPartyUIModel.OrionEligibilityState getEligibilityStateFromIneligibleReason(OrionGuestModel.PartyIneligibleReasonInfo partyIneligibleReasonInfo, OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent) {
        return partyIneligibleReasonInfo != null ? new OrionPartyUIModel.OrionEligibilityState.NotEligible(toNotEligibleMessage(partyIneligibleReasonInfo, orionFlexModsModifyPartyScreenContent), partyIneligibleReasonInfo.getReason(), partyIneligibleReasonInfo.getAdditionalReason()) : new OrionPartyUIModel.OrionEligibilityState.Eligible(null, 1, null);
    }

    private final TextWithAccessibility getNotEligibleDescription(String str, OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent) {
        Object orionIneligibleReason = orionFlexModsModifyPartyScreenContent.getIneligibleReasons().get(str);
        if (orionIneligibleReason == null) {
            this.crashHelper.recordHandledException(new UnknownIneligibleReasonException(str));
            orionIneligibleReason = new OrionFlexModsModifyPartyScreenContent.OrionIneligibleReason(new TextWithAccessibility("Unknown Conflict", (String) null, 2, (DefaultConstructorMarker) null));
        }
        return ((OrionFlexModsModifyPartyScreenContent.OrionIneligibleReason) orionIneligibleReason).getDescription();
    }

    private final TextWithAccessibility toNotEligibleMessage(OrionGuestModel.PartyIneligibleReasonInfo partyIneligibleReasonInfo, OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent) {
        if (!Intrinsics.areEqual(partyIneligibleReasonInfo.getReason(), "TOO_EARLY")) {
            return getNotEligibleDescription(partyIneligibleReasonInfo.getReason(), orionFlexModsModifyPartyScreenContent);
        }
        TextWithAccessibility notEligibleDescription = getNotEligibleDescription(partyIneligibleReasonInfo.getReason(), orionFlexModsModifyPartyScreenContent);
        String additionalReason = partyIneligibleReasonInfo.getAdditionalReason();
        if (additionalReason == null) {
            this.crashHelper.recordHandledException(new DisplayEligibleAfterIsMissingException());
            additionalReason = "";
        }
        return this.textReplacementHelper.getTooEarlyNotEligibleGuestMessage(notEligibleDescription, additionalReason);
    }

    @NotNull
    public final List<OrionPartySelectUIModel> map(@NotNull OrionFlexModsModifyPartyScreenContent screenContent, @NotNull List<OrionGuestModel> input, @NotNull OrionSelectionState selectionState) {
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        List<OrionGuestModel> list = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrionGuestModel orionGuestModel : list) {
            arrayList.add(new OrionPartySelectUIModel(selectionState.isGuestSelected(orionGuestModel.isAccountHolder(), orionGuestModel.getGuestId()), orionGuestModel.isAccountHolder(), orionGuestModel.getGuestId(), orionGuestModel.getGuestImage(), orionGuestModel.getDisplayedText(), orionGuestModel.isCastIssuedPass(), orionGuestModel.getAdmissionType(), getEligibilityStateFromIneligibleReason(orionGuestModel.getIneligibleReason(), screenContent), null, 256, null));
        }
        return arrayList;
    }
}

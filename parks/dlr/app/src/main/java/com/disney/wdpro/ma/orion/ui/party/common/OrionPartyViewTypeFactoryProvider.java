package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel.OrionCancelPartyScreenContent;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "", "getPartyScreenFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", OrionDeepLinkConstants.SCREEN_TYPE_KEY, "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType;", "MAPartyScreenType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyViewTypeFactoryProvider {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType;", "", "<init>", "()V", "CreateParty", "ChangeParty", "CancelParty", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType$CancelParty;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType$ChangeParty;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType$CreateParty;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MAPartyScreenType {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType$CancelParty;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CancelParty extends MAPartyScreenType {
            public static final int $stable = 8;

            @NotNull
            private final OrionCancelPartyScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CancelParty(@NotNull OrionCancelPartyScreenContent orionCancelPartyScreenContent) {
                super(null);
                Intrinsics.checkNotNullParameter(orionCancelPartyScreenContent, "screenContent");
                this.screenContent = orionCancelPartyScreenContent;
            }

            public static /* synthetic */ CancelParty copy$default(CancelParty cancelParty, OrionCancelPartyScreenContent orionCancelPartyScreenContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionCancelPartyScreenContent = cancelParty.screenContent;
                }
                return cancelParty.copy(orionCancelPartyScreenContent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionCancelPartyScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final CancelParty copy(@NotNull OrionCancelPartyScreenContent screenContent) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                return new CancelParty(screenContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CancelParty) && Intrinsics.areEqual(this.screenContent, ((CancelParty) other).screenContent);
            }

            @NotNull
            public final OrionCancelPartyScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return this.screenContent.hashCode();
            }

            @NotNull
            public String toString() {
                return "CancelParty(screenContent=" + this.screenContent + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType$ChangeParty;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "onAddAGuestClicked", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "getOnAddAGuestClicked", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ChangeParty extends MAPartyScreenType {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> onAddAGuestClicked;

            @NotNull
            private final OrionPartySelectionScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ChangeParty(@NotNull OrionPartySelectionScreenContent orionPartySelectionScreenContent, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(orionPartySelectionScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function0, "onAddAGuestClicked");
                this.screenContent = orionPartySelectionScreenContent;
                this.onAddAGuestClicked = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ChangeParty copy$default(ChangeParty changeParty, OrionPartySelectionScreenContent orionPartySelectionScreenContent, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionPartySelectionScreenContent = changeParty.screenContent;
                }
                if ((i & 2) != 0) {
                    function0 = changeParty.onAddAGuestClicked;
                }
                return changeParty.copy(orionPartySelectionScreenContent, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.onAddAGuestClicked;
            }

            @NotNull
            public final ChangeParty copy(@NotNull OrionPartySelectionScreenContent screenContent, @NotNull Function0<Unit> onAddAGuestClicked) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(onAddAGuestClicked, "onAddAGuestClicked");
                return new ChangeParty(screenContent, onAddAGuestClicked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ChangeParty)) {
                    return false;
                }
                ChangeParty changeParty = (ChangeParty) other;
                return Intrinsics.areEqual(this.screenContent, changeParty.screenContent) && Intrinsics.areEqual(this.onAddAGuestClicked, changeParty.onAddAGuestClicked);
            }

            @NotNull
            public final Function0<Unit> getOnAddAGuestClicked() {
                return this.onAddAGuestClicked;
            }

            @NotNull
            public final OrionPartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.onAddAGuestClicked.hashCode();
            }

            @NotNull
            public String toString() {
                return "ChangeParty(screenContent=" + this.screenContent + ", onAddAGuestClicked=" + this.onAddAGuestClicked + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType$CreateParty;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "onAddAGuestClicked", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "getOnAddAGuestClicked", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CreateParty extends MAPartyScreenType {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> onAddAGuestClicked;

            @NotNull
            private final OrionPartySelectionScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CreateParty(@NotNull OrionPartySelectionScreenContent orionPartySelectionScreenContent, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(orionPartySelectionScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function0, "onAddAGuestClicked");
                this.screenContent = orionPartySelectionScreenContent;
                this.onAddAGuestClicked = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CreateParty copy$default(CreateParty createParty, OrionPartySelectionScreenContent orionPartySelectionScreenContent, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionPartySelectionScreenContent = createParty.screenContent;
                }
                if ((i & 2) != 0) {
                    function0 = createParty.onAddAGuestClicked;
                }
                return createParty.copy(orionPartySelectionScreenContent, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.onAddAGuestClicked;
            }

            @NotNull
            public final CreateParty copy(@NotNull OrionPartySelectionScreenContent screenContent, @NotNull Function0<Unit> onAddAGuestClicked) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(onAddAGuestClicked, "onAddAGuestClicked");
                return new CreateParty(screenContent, onAddAGuestClicked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CreateParty)) {
                    return false;
                }
                CreateParty createParty = (CreateParty) other;
                return Intrinsics.areEqual(this.screenContent, createParty.screenContent) && Intrinsics.areEqual(this.onAddAGuestClicked, createParty.onAddAGuestClicked);
            }

            @NotNull
            public final Function0<Unit> getOnAddAGuestClicked() {
                return this.onAddAGuestClicked;
            }

            @NotNull
            public final OrionPartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.onAddAGuestClicked.hashCode();
            }

            @NotNull
            public String toString() {
                return "CreateParty(screenContent=" + this.screenContent + ", onAddAGuestClicked=" + this.onAddAGuestClicked + ")";
            }
        }

        public /* synthetic */ MAPartyScreenType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MAPartyScreenType() {
        }
    }

    @NotNull
    OrionPartyViewTypeFactory getPartyScreenFactory(@NotNull MAPartyScreenType screenType);
}

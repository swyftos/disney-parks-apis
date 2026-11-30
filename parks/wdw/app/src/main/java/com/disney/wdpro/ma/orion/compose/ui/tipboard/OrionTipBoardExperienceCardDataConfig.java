package com.disney.wdpro.ma.orion.compose.ui.tipboard;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardDataConfig;", "", ErrorBundle.DETAIL_ENTRY, "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceHeaderDetailsContentConfig;", "actionItems", "", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceHeaderDetailsContentConfig;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "getDetails", "()Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceHeaderDetailsContentConfig;", "getActionItems", "()Ljava/util/List;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionTipBoardExperienceCardDataConfig {
    public static final int $stable = 8;

    @NotNull
    private final List<OrionActionItemConfigurationModel> actionItems;

    @NotNull
    private final OrionExperienceHeaderDetailsContentConfig details;

    @NotNull
    private final Function0<Unit> onClick;

    public OrionTipBoardExperienceCardDataConfig(@NotNull OrionExperienceHeaderDetailsContentConfig orionExperienceHeaderDetailsContentConfig, @NotNull List<OrionActionItemConfigurationModel> list, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(orionExperienceHeaderDetailsContentConfig, ErrorBundle.DETAIL_ENTRY);
        Intrinsics.checkNotNullParameter(list, "actionItems");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        this.details = orionExperienceHeaderDetailsContentConfig;
        this.actionItems = list;
        this.onClick = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionTipBoardExperienceCardDataConfig copy$default(OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, OrionExperienceHeaderDetailsContentConfig orionExperienceHeaderDetailsContentConfig, List list, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            orionExperienceHeaderDetailsContentConfig = orionTipBoardExperienceCardDataConfig.details;
        }
        if ((i & 2) != 0) {
            list = orionTipBoardExperienceCardDataConfig.actionItems;
        }
        if ((i & 4) != 0) {
            function0 = orionTipBoardExperienceCardDataConfig.onClick;
        }
        return orionTipBoardExperienceCardDataConfig.copy(orionExperienceHeaderDetailsContentConfig, list, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionExperienceHeaderDetailsContentConfig getDetails() {
        return this.details;
    }

    @NotNull
    public final List<OrionActionItemConfigurationModel> component2() {
        return this.actionItems;
    }

    @NotNull
    public final Function0<Unit> component3() {
        return this.onClick;
    }

    @NotNull
    public final OrionTipBoardExperienceCardDataConfig copy(@NotNull OrionExperienceHeaderDetailsContentConfig details, @NotNull List<OrionActionItemConfigurationModel> actionItems, @NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(details, ErrorBundle.DETAIL_ENTRY);
        Intrinsics.checkNotNullParameter(actionItems, "actionItems");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new OrionTipBoardExperienceCardDataConfig(details, actionItems, onClick);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionTipBoardExperienceCardDataConfig)) {
            return false;
        }
        OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig = (OrionTipBoardExperienceCardDataConfig) other;
        return Intrinsics.areEqual(this.details, orionTipBoardExperienceCardDataConfig.details) && Intrinsics.areEqual(this.actionItems, orionTipBoardExperienceCardDataConfig.actionItems) && Intrinsics.areEqual(this.onClick, orionTipBoardExperienceCardDataConfig.onClick);
    }

    @NotNull
    public final List<OrionActionItemConfigurationModel> getActionItems() {
        return this.actionItems;
    }

    @NotNull
    public final OrionExperienceHeaderDetailsContentConfig getDetails() {
        return this.details;
    }

    @NotNull
    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public int hashCode() {
        return (((this.details.hashCode() * 31) + this.actionItems.hashCode()) * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionTipBoardExperienceCardDataConfig(details=" + this.details + ", actionItems=" + this.actionItems + ", onClick=" + this.onClick + ")";
    }
}

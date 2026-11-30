package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0015\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jk\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionModel;", "", "heading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "menuModel", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateMenuModel;", "menuSelectionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuItemInfoModel;", "", "cta", "ctaAction", "Ljava/time/LocalDate;", "warning", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWarningModel;", "priceDisclaimer", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateMenuModel;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWarningModel;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeading", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMenuModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateMenuModel;", "getMenuSelectionListener", "()Lkotlin/jvm/functions/Function1;", "getCta", "getCtaAction", "getWarning", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWarningModel;", "getPriceDisclaimer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAGenieIntroDateSelectionSectionModel {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility cta;

    @NotNull
    private final Function1<LocalDate, Unit> ctaAction;

    @NotNull
    private final TextWithAccessibility heading;

    @NotNull
    private final MAGenieIntroDateMenuModel menuModel;

    @NotNull
    private final Function1<MAGenieIntroMenuItemInfoModel, Unit> menuSelectionListener;

    @Nullable
    private final TextWithAccessibility priceDisclaimer;

    @Nullable
    private final MAGenieIntroWarningModel warning;

    /* JADX WARN: Multi-variable type inference failed */
    public MAGenieIntroDateSelectionSectionModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAGenieIntroDateMenuModel mAGenieIntroDateMenuModel, @NotNull Function1<? super MAGenieIntroMenuItemInfoModel, Unit> function1, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull Function1<? super LocalDate, Unit> function2, @Nullable MAGenieIntroWarningModel mAGenieIntroWarningModel, @Nullable TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "heading");
        Intrinsics.checkNotNullParameter(mAGenieIntroDateMenuModel, "menuModel");
        Intrinsics.checkNotNullParameter(function1, "menuSelectionListener");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "cta");
        Intrinsics.checkNotNullParameter(function2, "ctaAction");
        this.heading = textWithAccessibility;
        this.menuModel = mAGenieIntroDateMenuModel;
        this.menuSelectionListener = function1;
        this.cta = textWithAccessibility2;
        this.ctaAction = function2;
        this.warning = mAGenieIntroWarningModel;
        this.priceDisclaimer = textWithAccessibility3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAGenieIntroDateSelectionSectionModel copy$default(MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, TextWithAccessibility textWithAccessibility, MAGenieIntroDateMenuModel mAGenieIntroDateMenuModel, Function1 function1, TextWithAccessibility textWithAccessibility2, Function1 function2, MAGenieIntroWarningModel mAGenieIntroWarningModel, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAGenieIntroDateSelectionSectionModel.heading;
        }
        if ((i & 2) != 0) {
            mAGenieIntroDateMenuModel = mAGenieIntroDateSelectionSectionModel.menuModel;
        }
        if ((i & 4) != 0) {
            function1 = mAGenieIntroDateSelectionSectionModel.menuSelectionListener;
        }
        if ((i & 8) != 0) {
            textWithAccessibility2 = mAGenieIntroDateSelectionSectionModel.cta;
        }
        if ((i & 16) != 0) {
            function2 = mAGenieIntroDateSelectionSectionModel.ctaAction;
        }
        if ((i & 32) != 0) {
            mAGenieIntroWarningModel = mAGenieIntroDateSelectionSectionModel.warning;
        }
        if ((i & 64) != 0) {
            textWithAccessibility3 = mAGenieIntroDateSelectionSectionModel.priceDisclaimer;
        }
        MAGenieIntroWarningModel mAGenieIntroWarningModel2 = mAGenieIntroWarningModel;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        Function1 function3 = function2;
        Function1 function4 = function1;
        return mAGenieIntroDateSelectionSectionModel.copy(textWithAccessibility, mAGenieIntroDateMenuModel, function4, textWithAccessibility2, function3, mAGenieIntroWarningModel2, textWithAccessibility4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getHeading() {
        return this.heading;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAGenieIntroDateMenuModel getMenuModel() {
        return this.menuModel;
    }

    @NotNull
    public final Function1<MAGenieIntroMenuItemInfoModel, Unit> component3() {
        return this.menuSelectionListener;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getCta() {
        return this.cta;
    }

    @NotNull
    public final Function1<LocalDate, Unit> component5() {
        return this.ctaAction;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MAGenieIntroWarningModel getWarning() {
        return this.warning;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getPriceDisclaimer() {
        return this.priceDisclaimer;
    }

    @NotNull
    public final MAGenieIntroDateSelectionSectionModel copy(@NotNull TextWithAccessibility heading, @NotNull MAGenieIntroDateMenuModel menuModel, @NotNull Function1<? super MAGenieIntroMenuItemInfoModel, Unit> menuSelectionListener, @NotNull TextWithAccessibility cta, @NotNull Function1<? super LocalDate, Unit> ctaAction, @Nullable MAGenieIntroWarningModel warning, @Nullable TextWithAccessibility priceDisclaimer) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(menuModel, "menuModel");
        Intrinsics.checkNotNullParameter(menuSelectionListener, "menuSelectionListener");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(ctaAction, "ctaAction");
        return new MAGenieIntroDateSelectionSectionModel(heading, menuModel, menuSelectionListener, cta, ctaAction, warning, priceDisclaimer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroDateSelectionSectionModel)) {
            return false;
        }
        MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel = (MAGenieIntroDateSelectionSectionModel) other;
        return Intrinsics.areEqual(this.heading, mAGenieIntroDateSelectionSectionModel.heading) && Intrinsics.areEqual(this.menuModel, mAGenieIntroDateSelectionSectionModel.menuModel) && Intrinsics.areEqual(this.menuSelectionListener, mAGenieIntroDateSelectionSectionModel.menuSelectionListener) && Intrinsics.areEqual(this.cta, mAGenieIntroDateSelectionSectionModel.cta) && Intrinsics.areEqual(this.ctaAction, mAGenieIntroDateSelectionSectionModel.ctaAction) && Intrinsics.areEqual(this.warning, mAGenieIntroDateSelectionSectionModel.warning) && Intrinsics.areEqual(this.priceDisclaimer, mAGenieIntroDateSelectionSectionModel.priceDisclaimer);
    }

    @NotNull
    public final TextWithAccessibility getCta() {
        return this.cta;
    }

    @NotNull
    public final Function1<LocalDate, Unit> getCtaAction() {
        return this.ctaAction;
    }

    @NotNull
    public final TextWithAccessibility getHeading() {
        return this.heading;
    }

    @NotNull
    public final MAGenieIntroDateMenuModel getMenuModel() {
        return this.menuModel;
    }

    @NotNull
    public final Function1<MAGenieIntroMenuItemInfoModel, Unit> getMenuSelectionListener() {
        return this.menuSelectionListener;
    }

    @Nullable
    public final TextWithAccessibility getPriceDisclaimer() {
        return this.priceDisclaimer;
    }

    @Nullable
    public final MAGenieIntroWarningModel getWarning() {
        return this.warning;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.heading.hashCode() * 31) + this.menuModel.hashCode()) * 31) + this.menuSelectionListener.hashCode()) * 31) + this.cta.hashCode()) * 31) + this.ctaAction.hashCode()) * 31;
        MAGenieIntroWarningModel mAGenieIntroWarningModel = this.warning;
        int iHashCode2 = (iHashCode + (mAGenieIntroWarningModel == null ? 0 : mAGenieIntroWarningModel.hashCode())) * 31;
        TextWithAccessibility textWithAccessibility = this.priceDisclaimer;
        return iHashCode2 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroDateSelectionSectionModel(heading=" + this.heading + ", menuModel=" + this.menuModel + ", menuSelectionListener=" + this.menuSelectionListener + ", cta=" + this.cta + ", ctaAction=" + this.ctaAction + ", warning=" + this.warning + ", priceDisclaimer=" + this.priceDisclaimer + ")";
    }

    public /* synthetic */ MAGenieIntroDateSelectionSectionModel(TextWithAccessibility textWithAccessibility, MAGenieIntroDateMenuModel mAGenieIntroDateMenuModel, Function1 function1, TextWithAccessibility textWithAccessibility2, Function1 function2, MAGenieIntroWarningModel mAGenieIntroWarningModel, TextWithAccessibility textWithAccessibility3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, mAGenieIntroDateMenuModel, function1, textWithAccessibility2, function2, (i & 32) != 0 ? null : mAGenieIntroWarningModel, textWithAccessibility3);
    }
}

package com.disney.wdpro.ma.orion.payments.ui.one_click.legal;

import androidx.lifecycle.r1;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickTermsAndConditions;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickTermsAndConditionsRepository;
import com.disney.wdpro.ma.orion.payments.ui.one_click.Location;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewItemsCreator;", "legalViewItemCreator", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditionsRepository;", "legalContentRepository", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewItemsCreator;Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditionsRepository;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;", OrionPaymentAnalyticsConstants.LOCATION_KEY, "Lkotlin/Function0;", MAAnalyticsSList.EMPTY, "onAgreementCtaTappedAction", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsViewContent;", "init", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsViewContent;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewItemsCreator;", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions;", "legalContent", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions;", "LegalTermsViewContent", "LegalTermsType", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOneClickLegalViewModel extends r1 {

    @Nullable
    private final OrionOneClickTermsAndConditions legalContent;

    @NotNull
    private final OrionOneClickLegalViewItemsCreator legalViewItemCreator;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType;", MAAnalyticsSList.EMPTY, "<init>", "()V", "OtherLocationsType", "OntarioType", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType$OntarioType;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType$OtherLocationsType;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class LegalTermsType {

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType$OntarioType;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType;", "id", MAAnalyticsSList.EMPTY, "agreementCta", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType$OntarioType$AgreementCta;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType$OntarioType$AgreementCta;)V", "getId", "()Ljava/lang/String;", "getAgreementCta", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType$OntarioType$AgreementCta;", "AgreementCta", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OntarioType extends LegalTermsType {

            @NotNull
            private final AgreementCta agreementCta;

            @NotNull
            private final String id;

            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType$OntarioType$AgreementCta;", MAAnalyticsSList.EMPTY, "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "onTappedAction", "Lkotlin/Function0;", MAAnalyticsSList.EMPTY, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getOnTappedAction", "()Lkotlin/jvm/functions/Function0;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class AgreementCta {

                @NotNull
                private final Function0<Unit> onTappedAction;

                @NotNull
                private final TextWithAccessibility text;

                public AgreementCta(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
                    Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
                    Intrinsics.checkNotNullParameter(function0, "onTappedAction");
                    this.text = textWithAccessibility;
                    this.onTappedAction = function0;
                }

                @NotNull
                public final Function0<Unit> getOnTappedAction() {
                    return this.onTappedAction;
                }

                @NotNull
                public final TextWithAccessibility getText() {
                    return this.text;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OntarioType(@NotNull String str, @NotNull AgreementCta agreementCta) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(agreementCta, "agreementCta");
                this.id = str;
                this.agreementCta = agreementCta;
            }

            @NotNull
            public final AgreementCta getAgreementCta() {
                return this.agreementCta;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType$OtherLocationsType;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsType;", "id", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OtherLocationsType extends LegalTermsType {

            @NotNull
            private final String id;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OtherLocationsType(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                this.id = str;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }
        }

        public /* synthetic */ LegalTermsType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private LegalTermsType() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/legal/OrionOneClickLegalViewModel$LegalTermsViewContent;", MAAnalyticsSList.EMPTY, "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "viewItems", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getViewItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalTermsViewContent {

        @NotNull
        private final TextWithAccessibility screenTitle;

        @NotNull
        private final List<MADiffUtilAdapterItem> viewItems;

        public LegalTermsViewContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(list, "viewItems");
            this.screenTitle = textWithAccessibility;
            this.viewItems = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LegalTermsViewContent copy$default(LegalTermsViewContent legalTermsViewContent, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = legalTermsViewContent.screenTitle;
            }
            if ((i & 2) != 0) {
                list = legalTermsViewContent.viewItems;
            }
            return legalTermsViewContent.copy(textWithAccessibility, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final List<MADiffUtilAdapterItem> component2() {
            return this.viewItems;
        }

        @NotNull
        public final LegalTermsViewContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull List<? extends MADiffUtilAdapterItem> viewItems) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(viewItems, "viewItems");
            return new LegalTermsViewContent(screenTitle, viewItems);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalTermsViewContent)) {
                return false;
            }
            LegalTermsViewContent legalTermsViewContent = (LegalTermsViewContent) other;
            return Intrinsics.areEqual(this.screenTitle, legalTermsViewContent.screenTitle) && Intrinsics.areEqual(this.viewItems, legalTermsViewContent.viewItems);
        }

        @NotNull
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final List<MADiffUtilAdapterItem> getViewItems() {
            return this.viewItems;
        }

        public int hashCode() {
            return (this.screenTitle.hashCode() * 31) + this.viewItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "LegalTermsViewContent(screenTitle=" + this.screenTitle + ", viewItems=" + this.viewItems + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Location.values().length];
            try {
                iArr[Location.ONTARIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Location.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionOneClickLegalViewModel(@NotNull OrionOneClickLegalViewItemsCreator orionOneClickLegalViewItemsCreator, @NotNull OrionOneClickTermsAndConditionsRepository orionOneClickTermsAndConditionsRepository) {
        Intrinsics.checkNotNullParameter(orionOneClickLegalViewItemsCreator, "legalViewItemCreator");
        Intrinsics.checkNotNullParameter(orionOneClickTermsAndConditionsRepository, "legalContentRepository");
        this.legalViewItemCreator = orionOneClickLegalViewItemsCreator;
        this.legalContent = (OrionOneClickTermsAndConditions) ResultKt.getData(orionOneClickTermsAndConditionsRepository.getContent());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final LegalTermsViewContent init(@NotNull Location location, @Nullable Function0<Unit> onAgreementCtaTappedAction) throws NoWhenBranchMatchedException {
        LegalTermsType ontarioType;
        Intrinsics.checkNotNullParameter(location, OrionPaymentAnalyticsConstants.LOCATION_KEY);
        OrionOneClickTermsAndConditions orionOneClickTermsAndConditions = this.legalContent;
        if (orionOneClickTermsAndConditions != null) {
            String strName = location.name();
            int i = WhenMappings.$EnumSwitchMapping$0[location.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                ontarioType = new LegalTermsType.OtherLocationsType(strName);
            } else if (onAgreementCtaTappedAction != null) {
                ontarioType = new LegalTermsType.OntarioType(strName, new LegalTermsType.OntarioType.AgreementCta(this.legalContent.getAgreementCta(), onAgreementCtaTappedAction));
            }
            return new LegalTermsViewContent(orionOneClickTermsAndConditions.getScreenTitle(), this.legalViewItemCreator.invoke(ontarioType, orionOneClickTermsAndConditions.getLegalItems()));
        }
        return null;
    }
}

package com.disney.wdpro.ma.orion.ui.terms_and_condition.factory;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalItemContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionLegalPolicyContentV2;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalItemUiModel;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalPolicyUiModel;
import com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions.OrionTermsAndConditionsUiState;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickTermsAndConditions;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.config.OrionTermsAndConditionsNavData;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import j3.g3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J \u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000fH\u0002¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "screenState", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$ScreenState;", "createViewStateV2", "Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "copy", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalItemContentV2;", "createViewState", "legalItems", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions$LegalItem;", "ScreenState", "LegalTermsType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTermsAndConditionViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTermsAndConditionViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n113#2:161\n113#2:166\n113#2:167\n113#2:169\n113#2:174\n113#2:175\n1573#3:162\n1604#3,3:163\n1607#3:168\n1573#3:170\n1604#3,3:171\n1607#3:176\n*S KotlinDebug\n*F\n+ 1 OrionTermsAndConditionViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory\n*L\n84#1:161\n100#1:166\n111#1:167\n126#1:169\n142#1:174\n153#1:175\n90#1:162\n90#1:163,3\n90#1:168\n132#1:170\n132#1:171,3\n132#1:176\n*E\n"})
public final class OrionTermsAndConditionViewTypeFactory {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$LegalTermsType;", "", "<init>", "()V", "OtherLocationsType", "OntarioType", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$LegalTermsType$OntarioType;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$LegalTermsType$OtherLocationsType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class LegalTermsType {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$LegalTermsType$OntarioType;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$LegalTermsType;", OrionDeepLinkConstants.ID_KEY, "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "AgreementCta", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OntarioType extends LegalTermsType {
            public static final int $stable = 0;

            @NotNull
            private final String id;

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$LegalTermsType$OntarioType$AgreementCta;", "", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class AgreementCta {
                public static final int $stable = 8;

                @NotNull
                private final TextWithAccessibility text;

                public AgreementCta(@NotNull TextWithAccessibility textWithAccessibility) {
                    Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
                    this.text = textWithAccessibility;
                }

                @NotNull
                public final TextWithAccessibility getText() {
                    return this.text;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OntarioType(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ID_KEY);
                this.id = str;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$LegalTermsType$OtherLocationsType;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$LegalTermsType;", OrionDeepLinkConstants.ID_KEY, "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OtherLocationsType extends LegalTermsType {
            public static final int $stable = 0;

            @NotNull
            private final String id;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OtherLocationsType(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ID_KEY);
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

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$ScreenState;", "", "location", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;)V", "getLocation", "()Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;", "OrionTermsAndConditionsSuccessfulV2", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$ScreenState$OrionTermsAndConditionsSuccessfulV2;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 0;

        @NotNull
        private final OrionTermsAndConditionsNavData.Location location;

        public /* synthetic */ ScreenState(OrionTermsAndConditionsNavData.Location location, DefaultConstructorMarker defaultConstructorMarker) {
            this(location);
        }

        @NotNull
        public OrionTermsAndConditionsNavData.Location getLocation() {
            return this.location;
        }

        private ScreenState(OrionTermsAndConditionsNavData.Location location) {
            this.location = location;
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$ScreenState$OrionTermsAndConditionsSuccessfulV2;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$ScreenState;", "screenContent", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionLegalPolicyContentV2;", "location", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;", "modalDismissStateListener", "Lkotlin/Function0;", "", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Ljava/util/Map;", "getLocation", "()Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;", "getModalDismissStateListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionTermsAndConditionsSuccessfulV2 extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final OrionTermsAndConditionsNavData.Location location;

            @NotNull
            private final Function0<Unit> modalDismissStateListener;

            @NotNull
            private final Map<String, OrionLegalPolicyContentV2> screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OrionTermsAndConditionsSuccessfulV2(@NotNull Map<String, OrionLegalPolicyContentV2> map, @NotNull OrionTermsAndConditionsNavData.Location location, @NotNull Function0<Unit> function0) {
                super(location, null);
                Intrinsics.checkNotNullParameter(map, "screenContent");
                Intrinsics.checkNotNullParameter(location, "location");
                Intrinsics.checkNotNullParameter(function0, "modalDismissStateListener");
                this.screenContent = map;
                this.location = location;
                this.modalDismissStateListener = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrionTermsAndConditionsSuccessfulV2 copy$default(OrionTermsAndConditionsSuccessfulV2 orionTermsAndConditionsSuccessfulV2, Map map, OrionTermsAndConditionsNavData.Location location, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = orionTermsAndConditionsSuccessfulV2.screenContent;
                }
                if ((i & 2) != 0) {
                    location = orionTermsAndConditionsSuccessfulV2.location;
                }
                if ((i & 4) != 0) {
                    function0 = orionTermsAndConditionsSuccessfulV2.modalDismissStateListener;
                }
                return orionTermsAndConditionsSuccessfulV2.copy(map, location, function0);
            }

            @NotNull
            public final Map<String, OrionLegalPolicyContentV2> component1() {
                return this.screenContent;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionTermsAndConditionsNavData.Location getLocation() {
                return this.location;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.modalDismissStateListener;
            }

            @NotNull
            public final OrionTermsAndConditionsSuccessfulV2 copy(@NotNull Map<String, OrionLegalPolicyContentV2> screenContent, @NotNull OrionTermsAndConditionsNavData.Location location, @NotNull Function0<Unit> modalDismissStateListener) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(location, "location");
                Intrinsics.checkNotNullParameter(modalDismissStateListener, "modalDismissStateListener");
                return new OrionTermsAndConditionsSuccessfulV2(screenContent, location, modalDismissStateListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionTermsAndConditionsSuccessfulV2)) {
                    return false;
                }
                OrionTermsAndConditionsSuccessfulV2 orionTermsAndConditionsSuccessfulV2 = (OrionTermsAndConditionsSuccessfulV2) other;
                return Intrinsics.areEqual(this.screenContent, orionTermsAndConditionsSuccessfulV2.screenContent) && this.location == orionTermsAndConditionsSuccessfulV2.location && Intrinsics.areEqual(this.modalDismissStateListener, orionTermsAndConditionsSuccessfulV2.modalDismissStateListener);
            }

            @Override // com.disney.wdpro.ma.orion.ui.terms_and_condition.factory.OrionTermsAndConditionViewTypeFactory.ScreenState
            @NotNull
            public OrionTermsAndConditionsNavData.Location getLocation() {
                return this.location;
            }

            @NotNull
            public final Function0<Unit> getModalDismissStateListener() {
                return this.modalDismissStateListener;
            }

            @NotNull
            public final Map<String, OrionLegalPolicyContentV2> getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((this.screenContent.hashCode() * 31) + this.location.hashCode()) * 31) + this.modalDismissStateListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "OrionTermsAndConditionsSuccessfulV2(screenContent=" + this.screenContent + ", location=" + this.location + ", modalDismissStateListener=" + this.modalDismissStateListener + ")";
            }

            public /* synthetic */ OrionTermsAndConditionsSuccessfulV2(Map map, OrionTermsAndConditionsNavData.Location location, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(map, location, (i & 4) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.orion.ui.terms_and_condition.factory.a
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                } : function0);
            }
        }
    }

    @Inject
    public OrionTermsAndConditionViewTypeFactory() {
    }

    private final OrionLegalPolicyUiModel createViewState(TextWithAccessibility screenTitle, List<OrionOneClickTermsAndConditions.LegalItem> legalItems) {
        float f = 16;
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(screenTitle, 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), new MAPadding(h.h(f), h.h(f), h.h(f), h.h(f), (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null);
        ArrayList arrayList = new ArrayList();
        if (legalItems != null) {
            List<OrionOneClickTermsAndConditions.LegalItem> list = legalItems;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OrionOneClickTermsAndConditions.LegalItem legalItem = (OrionOneClickTermsAndConditions.LegalItem) obj;
                TextWithAccessibility heading = legalItem.getHeading();
                if (heading == null) {
                    heading = TextWithAccessibility.Companion.empty();
                }
                TextWithAccessibility textWithAccessibility = heading;
                MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
                MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
                MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
                g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null);
                j.a aVar = j.b;
                MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(textWithAccessibility, aVar.f(), g3Var, new MAPadding(h.h(f), h.h(5), h.h(f), h.h(f), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
                TextWithAccessibility paragraph = legalItem.getParagraph();
                if (paragraph == null) {
                    paragraph = TextWithAccessibility.Companion.empty();
                }
                arrayList.add(new OrionLegalItemUiModel(mATextStyleConfig2, (MATextStyleConfig) null, new MATextStyleConfig(paragraph, aVar.f(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), new MAPadding(0.0f, 0.0f, h.h(f), h.h(f), 3, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null)));
                arrayList2.add(Unit.INSTANCE);
                i = i2;
            }
        }
        return new OrionLegalPolicyUiModel(mATextStyleConfig, arrayList);
    }

    private final OrionLegalPolicyUiModel createViewStateV2(TextWithAccessibility screenTitle, List<OrionGenieLegalItemContentV2> copy) {
        float f = 16;
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(screenTitle, 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), new MAPadding(h.h(f), h.h(f), h.h(f), h.h(f), (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null);
        ArrayList arrayList = new ArrayList();
        List<OrionGenieLegalItemContentV2> list = copy;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionGenieLegalItemContentV2 orionGenieLegalItemContentV2 = (OrionGenieLegalItemContentV2) obj;
            TextWithAccessibility header = orionGenieLegalItemContentV2.getHeader();
            if (header == null) {
                header = TextWithAccessibility.Companion.empty();
            }
            TextWithAccessibility textWithAccessibility = header;
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null);
            j.a aVar = j.b;
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(textWithAccessibility, aVar.f(), g3Var, new MAPadding(h.h(f), h.h(5), h.h(f), h.h(f), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
            TextWithAccessibility paragraph = orionGenieLegalItemContentV2.getParagraph();
            if (paragraph == null) {
                paragraph = TextWithAccessibility.Companion.empty();
            }
            arrayList.add(new OrionLegalItemUiModel(mATextStyleConfig2, (MATextStyleConfig) null, new MATextStyleConfig(paragraph, aVar.f(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), new MAPadding(0.0f, 0.0f, h.h(f), h.h(f), 3, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null)));
            arrayList2.add(Unit.INSTANCE);
            i = i2;
        }
        return new OrionLegalPolicyUiModel(mATextStyleConfig, arrayList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<OrionTermsAndConditionsUiState> invoke(@NotNull ScreenState screenState) throws NoWhenBranchMatchedException {
        TextWithAccessibility textWithAccessibilityEmpty;
        List<OrionGenieLegalItemContentV2> listEmptyList;
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (!(screenState instanceof ScreenState.OrionTermsAndConditionsSuccessfulV2)) {
                throw new NoWhenBranchMatchedException();
            }
            Map<String, OrionLegalPolicyContentV2> screenContent = ((ScreenState.OrionTermsAndConditionsSuccessfulV2) screenState).getScreenContent();
            String strName = ((ScreenState.OrionTermsAndConditionsSuccessfulV2) screenState).getLocation().name();
            OrionLegalPolicyContentV2 orionLegalPolicyContentV2 = screenContent.get(strName);
            if (orionLegalPolicyContentV2 == null || (textWithAccessibilityEmpty = orionLegalPolicyContentV2.getScreenTitle()) == null) {
                textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
            }
            OrionLegalPolicyContentV2 orionLegalPolicyContentV3 = screenContent.get(strName);
            if (orionLegalPolicyContentV3 == null || (listEmptyList = orionLegalPolicyContentV3.getCopy()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new Result.Success(new OrionTermsAndConditionsUiState.ContentRetrieved(createViewStateV2(textWithAccessibilityEmpty, listEmptyList), ((ScreenState.OrionTermsAndConditionsSuccessfulV2) screenState).getModalDismissStateListener()));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}

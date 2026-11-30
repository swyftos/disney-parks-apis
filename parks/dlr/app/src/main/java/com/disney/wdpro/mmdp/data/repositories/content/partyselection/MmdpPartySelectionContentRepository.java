package com.disney.wdpro.mmdp.data.repositories.content.partyselection;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.content.MmdpNfcDisabledDialogContent;
import com.disney.wdpro.mmdp.data.model.content.MmdpPartySelectionCommonContent;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0007\bJ\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;", "", "getPartySelectionContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent;", "screenVariation", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$ScreenVariation;", "ScreenVariation", "MmdpPartySelectionScreenVariationContent", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpPartySelectionContentRepository {

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent;", "", "commonContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;)V", "getCommonContent", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;", "MmdpEnrollmentScreenVariationContent", "MmdpAddPassesScreenVariationContent", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpAddPassesScreenVariationContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class MmdpPartySelectionScreenVariationContent {

        @NotNull
        private final MmdpPartySelectionCommonContent commonContent;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpAddPassesScreenVariationContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent;", "commonContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;", "addPassesGuestsHeader", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "getAddPassesGuestsHeader", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class MmdpAddPassesScreenVariationContent extends MmdpPartySelectionScreenVariationContent {

            @NotNull
            private final MmdpAccessibilityText addPassesGuestsHeader;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MmdpAddPassesScreenVariationContent(@NotNull MmdpPartySelectionCommonContent mmdpPartySelectionCommonContent, @NotNull MmdpAccessibilityText mmdpAccessibilityText) {
                super(mmdpPartySelectionCommonContent, null);
                Intrinsics.checkNotNullParameter(mmdpPartySelectionCommonContent, "commonContent");
                Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "addPassesGuestsHeader");
                this.addPassesGuestsHeader = mmdpAccessibilityText;
            }

            @NotNull
            public final MmdpAccessibilityText getAddPassesGuestsHeader() {
                return this.addPassesGuestsHeader;
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent;", "commonContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;", "loggedUserPassTitle", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "managedGuestsPassesTitle", "nfcDisabledDialog", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;)V", "getLoggedUserPassTitle", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getManagedGuestsPassesTitle", "getNfcDisabledDialog", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;", "MmdpEnrollmentWithEasterEgg", "MmdpEnrollmentWithoutEasterEgg", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent$MmdpEnrollmentWithEasterEgg;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent$MmdpEnrollmentWithoutEasterEgg;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static abstract class MmdpEnrollmentScreenVariationContent extends MmdpPartySelectionScreenVariationContent {

            @NotNull
            private final MmdpAccessibilityText loggedUserPassTitle;

            @NotNull
            private final MmdpAccessibilityText managedGuestsPassesTitle;

            @NotNull
            private final MmdpNfcDisabledDialogContent nfcDisabledDialog;

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent$MmdpEnrollmentWithEasterEgg;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent;", "commonContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;", "loggedUserPassTitle", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "managedGuestsPassesTitle", "nfcDisabledDialog", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;", "easterEggLottieJsonUrl", "", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;Ljava/lang/String;)V", "getEasterEggLottieJsonUrl", "()Ljava/lang/String;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
            public static final class MmdpEnrollmentWithEasterEgg extends MmdpEnrollmentScreenVariationContent {

                @NotNull
                private final String easterEggLottieJsonUrl;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MmdpEnrollmentWithEasterEgg(@NotNull MmdpPartySelectionCommonContent mmdpPartySelectionCommonContent, @NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull MmdpAccessibilityText mmdpAccessibilityText2, @NotNull MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent, @NotNull String str) {
                    super(mmdpPartySelectionCommonContent, mmdpAccessibilityText, mmdpAccessibilityText2, mmdpNfcDisabledDialogContent, null);
                    Intrinsics.checkNotNullParameter(mmdpPartySelectionCommonContent, "commonContent");
                    Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "loggedUserPassTitle");
                    Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "managedGuestsPassesTitle");
                    Intrinsics.checkNotNullParameter(mmdpNfcDisabledDialogContent, "nfcDisabledDialog");
                    Intrinsics.checkNotNullParameter(str, "easterEggLottieJsonUrl");
                    this.easterEggLottieJsonUrl = str;
                }

                @NotNull
                public final String getEasterEggLottieJsonUrl() {
                    return this.easterEggLottieJsonUrl;
                }
            }

            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent$MmdpEnrollmentWithoutEasterEgg;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent;", "commonContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;", "loggedUserPassTitle", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "managedGuestsPassesTitle", "nfcDisabledDialog", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;)V", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
            public static final class MmdpEnrollmentWithoutEasterEgg extends MmdpEnrollmentScreenVariationContent {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MmdpEnrollmentWithoutEasterEgg(@NotNull MmdpPartySelectionCommonContent mmdpPartySelectionCommonContent, @NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull MmdpAccessibilityText mmdpAccessibilityText2, @NotNull MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent) {
                    super(mmdpPartySelectionCommonContent, mmdpAccessibilityText, mmdpAccessibilityText2, mmdpNfcDisabledDialogContent, null);
                    Intrinsics.checkNotNullParameter(mmdpPartySelectionCommonContent, "commonContent");
                    Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "loggedUserPassTitle");
                    Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "managedGuestsPassesTitle");
                    Intrinsics.checkNotNullParameter(mmdpNfcDisabledDialogContent, "nfcDisabledDialog");
                }
            }

            public /* synthetic */ MmdpEnrollmentScreenVariationContent(MmdpPartySelectionCommonContent mmdpPartySelectionCommonContent, MmdpAccessibilityText mmdpAccessibilityText, MmdpAccessibilityText mmdpAccessibilityText2, MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent, DefaultConstructorMarker defaultConstructorMarker) {
                this(mmdpPartySelectionCommonContent, mmdpAccessibilityText, mmdpAccessibilityText2, mmdpNfcDisabledDialogContent);
            }

            @NotNull
            public final MmdpAccessibilityText getLoggedUserPassTitle() {
                return this.loggedUserPassTitle;
            }

            @NotNull
            public final MmdpAccessibilityText getManagedGuestsPassesTitle() {
                return this.managedGuestsPassesTitle;
            }

            @NotNull
            public final MmdpNfcDisabledDialogContent getNfcDisabledDialog() {
                return this.nfcDisabledDialog;
            }

            private MmdpEnrollmentScreenVariationContent(MmdpPartySelectionCommonContent mmdpPartySelectionCommonContent, MmdpAccessibilityText mmdpAccessibilityText, MmdpAccessibilityText mmdpAccessibilityText2, MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent) {
                super(mmdpPartySelectionCommonContent, null);
                this.loggedUserPassTitle = mmdpAccessibilityText;
                this.managedGuestsPassesTitle = mmdpAccessibilityText2;
                this.nfcDisabledDialog = mmdpNfcDisabledDialogContent;
            }
        }

        public /* synthetic */ MmdpPartySelectionScreenVariationContent(MmdpPartySelectionCommonContent mmdpPartySelectionCommonContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(mmdpPartySelectionCommonContent);
        }

        @NotNull
        public final MmdpPartySelectionCommonContent getCommonContent() {
            return this.commonContent;
        }

        private MmdpPartySelectionScreenVariationContent(MmdpPartySelectionCommonContent mmdpPartySelectionCommonContent) {
            this.commonContent = mmdpPartySelectionCommonContent;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$ScreenVariation;", "", "<init>", "(Ljava/lang/String;I)V", "FIRST_TIME_ENROLLMENT", "ADD_MORE_PASSES", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum ScreenVariation {
        FIRST_TIME_ENROLLMENT,
        ADD_MORE_PASSES;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ScreenVariation> getEntries() {
            return $ENTRIES;
        }
    }

    @NotNull
    Result<MmdpPartySelectionScreenVariationContent> getPartySelectionContent(@NotNull ScreenVariation screenVariation);
}

package com.disney.wdpro.ma.orion.compose.ui;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import com.disney.wdpro.ma.orion.compose.OrionExperienceDetailsContentConfiguration;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u000201BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J_\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig;", "", "detailsContent", "Lcom/disney/wdpro/ma/orion/compose/OrionExperienceDetailsContentConfiguration;", "assetInfo", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig$OrionBookedTimeAssetInfo;", "errorReason", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "bookedTime", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig$OrionBookedTimeAssetWithText;", "standBy", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration;", "flex", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/OrionExperienceDetailsContentConfiguration;Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig$OrionBookedTimeAssetInfo;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig$OrionBookedTimeAssetWithText;Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration;Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration;Lkotlin/jvm/functions/Function0;)V", "getDetailsContent", "()Lcom/disney/wdpro/ma/orion/compose/OrionExperienceDetailsContentConfiguration;", "getAssetInfo", "()Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig$OrionBookedTimeAssetInfo;", "getErrorReason", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getBookedTime", "()Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig$OrionBookedTimeAssetWithText;", "getStandBy", "()Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration;", "getFlex", "()Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "OrionBookedTimeAssetWithText", "OrionBookedTimeAssetInfo", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionModifyExperienceCardDataConfig {
    public static final int $stable = 8;

    @Nullable
    private final OrionBookedTimeAssetInfo assetInfo;

    @Nullable
    private final OrionBookedTimeAssetWithText bookedTime;

    @NotNull
    private final OrionExperienceDetailsContentConfiguration detailsContent;

    @Nullable
    private final TextWithAccessibility errorReason;

    @Nullable
    private final OrionExperienceFlexContentConfiguration flex;

    @NotNull
    private final Function0<Unit> onClick;

    @Nullable
    private final OrionExperienceStandByContentConfiguration standBy;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig$OrionBookedTimeAssetInfo;", "", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "<init>", "(JLcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-0d7_KjU", "()J", "component1", "component2", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "copy-DxMtmZc", "(JLcom/disney/wdpro/ma/support/assets/MAAssetType;)Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig$OrionBookedTimeAssetInfo;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getBackgroundColor-0d7_KjU", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAssetType", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionBookedTimeAssetInfo {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType assetType;
        private final long backgroundColor;

        public /* synthetic */ OrionBookedTimeAssetInfo(long j, MAAssetType mAAssetType, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, mAAssetType);
        }

        /* JADX INFO: renamed from: copy-DxMtmZc$default, reason: not valid java name */
        public static /* synthetic */ OrionBookedTimeAssetInfo m257copyDxMtmZc$default(OrionBookedTimeAssetInfo orionBookedTimeAssetInfo, long j, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                j = orionBookedTimeAssetInfo.backgroundColor;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionBookedTimeAssetInfo.assetType;
            }
            return orionBookedTimeAssetInfo.m259copyDxMtmZc(j, mAAssetType);
        }

        /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
        public final long getBackgroundColor() {
            return this.backgroundColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-DxMtmZc, reason: not valid java name */
        public final OrionBookedTimeAssetInfo m259copyDxMtmZc(long backgroundColor, @NotNull MAAssetType assetType) {
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            return new OrionBookedTimeAssetInfo(backgroundColor, assetType, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionBookedTimeAssetInfo)) {
                return false;
            }
            OrionBookedTimeAssetInfo orionBookedTimeAssetInfo = (OrionBookedTimeAssetInfo) other;
            return i0.s(this.backgroundColor, orionBookedTimeAssetInfo.backgroundColor) && Intrinsics.areEqual(this.assetType, orionBookedTimeAssetInfo.assetType);
        }

        @NotNull
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        /* JADX INFO: renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
        public final long m260getBackgroundColor0d7_KjU() {
            return this.backgroundColor;
        }

        public int hashCode() {
            return (i0.y(this.backgroundColor) * 31) + this.assetType.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionBookedTimeAssetInfo(backgroundColor=" + i0.z(this.backgroundColor) + ", assetType=" + this.assetType + ")";
        }

        private OrionBookedTimeAssetInfo(long j, MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
            this.backgroundColor = j;
            this.assetType = mAAssetType;
        }

        public /* synthetic */ OrionBookedTimeAssetInfo(long j, MAAssetType mAAssetType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? k0.d(4294498815L) : j, mAAssetType, null);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig$OrionBookedTimeAssetWithText;", "", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionBookedTimeAssetWithText {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType assetType;

        @NotNull
        private final TextWithAccessibility text;

        public OrionBookedTimeAssetWithText(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.assetType = mAAssetType;
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ OrionBookedTimeAssetWithText copy$default(OrionBookedTimeAssetWithText orionBookedTimeAssetWithText, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionBookedTimeAssetWithText.assetType;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orionBookedTimeAssetWithText.text;
            }
            return orionBookedTimeAssetWithText.copy(mAAssetType, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final OrionBookedTimeAssetWithText copy(@NotNull MAAssetType assetType, @NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new OrionBookedTimeAssetWithText(assetType, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionBookedTimeAssetWithText)) {
                return false;
            }
            OrionBookedTimeAssetWithText orionBookedTimeAssetWithText = (OrionBookedTimeAssetWithText) other;
            return Intrinsics.areEqual(this.assetType, orionBookedTimeAssetWithText.assetType) && Intrinsics.areEqual(this.text, orionBookedTimeAssetWithText.text);
        }

        @NotNull
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.assetType.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionBookedTimeAssetWithText(assetType=" + this.assetType + ", text=" + this.text + ")";
        }
    }

    public OrionModifyExperienceCardDataConfig(@NotNull OrionExperienceDetailsContentConfiguration orionExperienceDetailsContentConfiguration, @Nullable OrionBookedTimeAssetInfo orionBookedTimeAssetInfo, @Nullable TextWithAccessibility textWithAccessibility, @Nullable OrionBookedTimeAssetWithText orionBookedTimeAssetWithText, @Nullable OrionExperienceStandByContentConfiguration orionExperienceStandByContentConfiguration, @Nullable OrionExperienceFlexContentConfiguration orionExperienceFlexContentConfiguration, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(orionExperienceDetailsContentConfiguration, "detailsContent");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        this.detailsContent = orionExperienceDetailsContentConfiguration;
        this.assetInfo = orionBookedTimeAssetInfo;
        this.errorReason = textWithAccessibility;
        this.bookedTime = orionBookedTimeAssetWithText;
        this.standBy = orionExperienceStandByContentConfiguration;
        this.flex = orionExperienceFlexContentConfiguration;
        this.onClick = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionModifyExperienceCardDataConfig copy$default(OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, OrionExperienceDetailsContentConfiguration orionExperienceDetailsContentConfiguration, OrionBookedTimeAssetInfo orionBookedTimeAssetInfo, TextWithAccessibility textWithAccessibility, OrionBookedTimeAssetWithText orionBookedTimeAssetWithText, OrionExperienceStandByContentConfiguration orionExperienceStandByContentConfiguration, OrionExperienceFlexContentConfiguration orionExperienceFlexContentConfiguration, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            orionExperienceDetailsContentConfiguration = orionModifyExperienceCardDataConfig.detailsContent;
        }
        if ((i & 2) != 0) {
            orionBookedTimeAssetInfo = orionModifyExperienceCardDataConfig.assetInfo;
        }
        if ((i & 4) != 0) {
            textWithAccessibility = orionModifyExperienceCardDataConfig.errorReason;
        }
        if ((i & 8) != 0) {
            orionBookedTimeAssetWithText = orionModifyExperienceCardDataConfig.bookedTime;
        }
        if ((i & 16) != 0) {
            orionExperienceStandByContentConfiguration = orionModifyExperienceCardDataConfig.standBy;
        }
        if ((i & 32) != 0) {
            orionExperienceFlexContentConfiguration = orionModifyExperienceCardDataConfig.flex;
        }
        if ((i & 64) != 0) {
            function0 = orionModifyExperienceCardDataConfig.onClick;
        }
        OrionExperienceFlexContentConfiguration orionExperienceFlexContentConfiguration2 = orionExperienceFlexContentConfiguration;
        Function0 function1 = function0;
        OrionExperienceStandByContentConfiguration orionExperienceStandByContentConfiguration2 = orionExperienceStandByContentConfiguration;
        TextWithAccessibility textWithAccessibility2 = textWithAccessibility;
        return orionModifyExperienceCardDataConfig.copy(orionExperienceDetailsContentConfiguration, orionBookedTimeAssetInfo, textWithAccessibility2, orionBookedTimeAssetWithText, orionExperienceStandByContentConfiguration2, orionExperienceFlexContentConfiguration2, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionExperienceDetailsContentConfiguration getDetailsContent() {
        return this.detailsContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionBookedTimeAssetInfo getAssetInfo() {
        return this.assetInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getErrorReason() {
        return this.errorReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionBookedTimeAssetWithText getBookedTime() {
        return this.bookedTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionExperienceStandByContentConfiguration getStandBy() {
        return this.standBy;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionExperienceFlexContentConfiguration getFlex() {
        return this.flex;
    }

    @NotNull
    public final Function0<Unit> component7() {
        return this.onClick;
    }

    @NotNull
    public final OrionModifyExperienceCardDataConfig copy(@NotNull OrionExperienceDetailsContentConfiguration detailsContent, @Nullable OrionBookedTimeAssetInfo assetInfo, @Nullable TextWithAccessibility errorReason, @Nullable OrionBookedTimeAssetWithText bookedTime, @Nullable OrionExperienceStandByContentConfiguration standBy, @Nullable OrionExperienceFlexContentConfiguration flex, @NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(detailsContent, "detailsContent");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new OrionModifyExperienceCardDataConfig(detailsContent, assetInfo, errorReason, bookedTime, standBy, flex, onClick);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionModifyExperienceCardDataConfig)) {
            return false;
        }
        OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig = (OrionModifyExperienceCardDataConfig) other;
        return Intrinsics.areEqual(this.detailsContent, orionModifyExperienceCardDataConfig.detailsContent) && Intrinsics.areEqual(this.assetInfo, orionModifyExperienceCardDataConfig.assetInfo) && Intrinsics.areEqual(this.errorReason, orionModifyExperienceCardDataConfig.errorReason) && Intrinsics.areEqual(this.bookedTime, orionModifyExperienceCardDataConfig.bookedTime) && Intrinsics.areEqual(this.standBy, orionModifyExperienceCardDataConfig.standBy) && Intrinsics.areEqual(this.flex, orionModifyExperienceCardDataConfig.flex) && Intrinsics.areEqual(this.onClick, orionModifyExperienceCardDataConfig.onClick);
    }

    @Nullable
    public final OrionBookedTimeAssetInfo getAssetInfo() {
        return this.assetInfo;
    }

    @Nullable
    public final OrionBookedTimeAssetWithText getBookedTime() {
        return this.bookedTime;
    }

    @NotNull
    public final OrionExperienceDetailsContentConfiguration getDetailsContent() {
        return this.detailsContent;
    }

    @Nullable
    public final TextWithAccessibility getErrorReason() {
        return this.errorReason;
    }

    @Nullable
    public final OrionExperienceFlexContentConfiguration getFlex() {
        return this.flex;
    }

    @NotNull
    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    @Nullable
    public final OrionExperienceStandByContentConfiguration getStandBy() {
        return this.standBy;
    }

    public int hashCode() {
        int iHashCode = this.detailsContent.hashCode() * 31;
        OrionBookedTimeAssetInfo orionBookedTimeAssetInfo = this.assetInfo;
        int iHashCode2 = (iHashCode + (orionBookedTimeAssetInfo == null ? 0 : orionBookedTimeAssetInfo.hashCode())) * 31;
        TextWithAccessibility textWithAccessibility = this.errorReason;
        int iHashCode3 = (iHashCode2 + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
        OrionBookedTimeAssetWithText orionBookedTimeAssetWithText = this.bookedTime;
        int iHashCode4 = (iHashCode3 + (orionBookedTimeAssetWithText == null ? 0 : orionBookedTimeAssetWithText.hashCode())) * 31;
        OrionExperienceStandByContentConfiguration orionExperienceStandByContentConfiguration = this.standBy;
        int iHashCode5 = (iHashCode4 + (orionExperienceStandByContentConfiguration == null ? 0 : orionExperienceStandByContentConfiguration.hashCode())) * 31;
        OrionExperienceFlexContentConfiguration orionExperienceFlexContentConfiguration = this.flex;
        return ((iHashCode5 + (orionExperienceFlexContentConfiguration != null ? orionExperienceFlexContentConfiguration.hashCode() : 0)) * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionModifyExperienceCardDataConfig(detailsContent=" + this.detailsContent + ", assetInfo=" + this.assetInfo + ", errorReason=" + this.errorReason + ", bookedTime=" + this.bookedTime + ", standBy=" + this.standBy + ", flex=" + this.flex + ", onClick=" + this.onClick + ")";
    }

    public /* synthetic */ OrionModifyExperienceCardDataConfig(OrionExperienceDetailsContentConfiguration orionExperienceDetailsContentConfiguration, OrionBookedTimeAssetInfo orionBookedTimeAssetInfo, TextWithAccessibility textWithAccessibility, OrionBookedTimeAssetWithText orionBookedTimeAssetWithText, OrionExperienceStandByContentConfiguration orionExperienceStandByContentConfiguration, OrionExperienceFlexContentConfiguration orionExperienceFlexContentConfiguration, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionExperienceDetailsContentConfiguration, (i & 2) != 0 ? null : orionBookedTimeAssetInfo, (i & 4) != 0 ? null : textWithAccessibility, (i & 8) != 0 ? null : orionBookedTimeAssetWithText, orionExperienceStandByContentConfiguration, orionExperienceFlexContentConfiguration, function0);
    }
}

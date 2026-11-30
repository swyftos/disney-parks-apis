package com.disney.wdpro.ma.orion.ui.common.models;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JN\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "", "isTranslucent", "", "message", "", "animationStyle", "", "elapsedLoadingMessage", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "elapsedLoadingMessageThresholdInSeconds", "", "loaderTag", "<init>", "(ZLjava/lang/String;ILcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;Ljava/lang/String;)V", "()Z", "getMessage", "()Ljava/lang/String;", "getAnimationStyle", "()I", "getElapsedLoadingMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getElapsedLoadingMessageThresholdInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLoaderTag", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZLjava/lang/String;ILcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFullScreenLoaderConfig {
    public static final int $stable = 8;
    private final int animationStyle;

    @Nullable
    private final TextWithAccessibility elapsedLoadingMessage;

    @Nullable
    private final Long elapsedLoadingMessageThresholdInSeconds;
    private final boolean isTranslucent;

    @NotNull
    private final String loaderTag;

    @NotNull
    private final String message;

    public OrionFullScreenLoaderConfig(boolean z, @NotNull String str, int i, @Nullable TextWithAccessibility textWithAccessibility, @Nullable Long l, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(str2, "loaderTag");
        this.isTranslucent = z;
        this.message = str;
        this.animationStyle = i;
        this.elapsedLoadingMessage = textWithAccessibility;
        this.elapsedLoadingMessageThresholdInSeconds = l;
        this.loaderTag = str2;
    }

    public static /* synthetic */ OrionFullScreenLoaderConfig copy$default(OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, boolean z, String str, int i, TextWithAccessibility textWithAccessibility, Long l, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = orionFullScreenLoaderConfig.isTranslucent;
        }
        if ((i2 & 2) != 0) {
            str = orionFullScreenLoaderConfig.message;
        }
        if ((i2 & 4) != 0) {
            i = orionFullScreenLoaderConfig.animationStyle;
        }
        if ((i2 & 8) != 0) {
            textWithAccessibility = orionFullScreenLoaderConfig.elapsedLoadingMessage;
        }
        if ((i2 & 16) != 0) {
            l = orionFullScreenLoaderConfig.elapsedLoadingMessageThresholdInSeconds;
        }
        if ((i2 & 32) != 0) {
            str2 = orionFullScreenLoaderConfig.loaderTag;
        }
        Long l2 = l;
        String str3 = str2;
        return orionFullScreenLoaderConfig.copy(z, str, i, textWithAccessibility, l2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsTranslucent() {
        return this.isTranslucent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAnimationStyle() {
        return this.animationStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getElapsedLoadingMessage() {
        return this.elapsedLoadingMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getElapsedLoadingMessageThresholdInSeconds() {
        return this.elapsedLoadingMessageThresholdInSeconds;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLoaderTag() {
        return this.loaderTag;
    }

    @NotNull
    public final OrionFullScreenLoaderConfig copy(boolean isTranslucent, @NotNull String message, int animationStyle, @Nullable TextWithAccessibility elapsedLoadingMessage, @Nullable Long elapsedLoadingMessageThresholdInSeconds, @NotNull String loaderTag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(loaderTag, "loaderTag");
        return new OrionFullScreenLoaderConfig(isTranslucent, message, animationStyle, elapsedLoadingMessage, elapsedLoadingMessageThresholdInSeconds, loaderTag);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFullScreenLoaderConfig)) {
            return false;
        }
        OrionFullScreenLoaderConfig orionFullScreenLoaderConfig = (OrionFullScreenLoaderConfig) other;
        return this.isTranslucent == orionFullScreenLoaderConfig.isTranslucent && Intrinsics.areEqual(this.message, orionFullScreenLoaderConfig.message) && this.animationStyle == orionFullScreenLoaderConfig.animationStyle && Intrinsics.areEqual(this.elapsedLoadingMessage, orionFullScreenLoaderConfig.elapsedLoadingMessage) && Intrinsics.areEqual(this.elapsedLoadingMessageThresholdInSeconds, orionFullScreenLoaderConfig.elapsedLoadingMessageThresholdInSeconds) && Intrinsics.areEqual(this.loaderTag, orionFullScreenLoaderConfig.loaderTag);
    }

    public final int getAnimationStyle() {
        return this.animationStyle;
    }

    @Nullable
    public final TextWithAccessibility getElapsedLoadingMessage() {
        return this.elapsedLoadingMessage;
    }

    @Nullable
    public final Long getElapsedLoadingMessageThresholdInSeconds() {
        return this.elapsedLoadingMessageThresholdInSeconds;
    }

    @NotNull
    public final String getLoaderTag() {
        return this.loaderTag;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.isTranslucent) * 31) + this.message.hashCode()) * 31) + Integer.hashCode(this.animationStyle)) * 31;
        TextWithAccessibility textWithAccessibility = this.elapsedLoadingMessage;
        int iHashCode2 = (iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
        Long l = this.elapsedLoadingMessageThresholdInSeconds;
        return ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31) + this.loaderTag.hashCode();
    }

    public final boolean isTranslucent() {
        return this.isTranslucent;
    }

    @NotNull
    public String toString() {
        return "OrionFullScreenLoaderConfig(isTranslucent=" + this.isTranslucent + ", message=" + this.message + ", animationStyle=" + this.animationStyle + ", elapsedLoadingMessage=" + this.elapsedLoadingMessage + ", elapsedLoadingMessageThresholdInSeconds=" + this.elapsedLoadingMessageThresholdInSeconds + ", loaderTag=" + this.loaderTag + ")";
    }

    public /* synthetic */ OrionFullScreenLoaderConfig(boolean z, String str, int i, TextWithAccessibility textWithAccessibility, Long l, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, i, (i2 & 8) != 0 ? null : textWithAccessibility, (i2 & 16) != 0 ? null : l, (i2 & 32) != 0 ? "" : str2);
    }
}

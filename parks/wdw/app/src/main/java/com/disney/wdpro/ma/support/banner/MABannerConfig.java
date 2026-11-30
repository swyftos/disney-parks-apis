package com.disney.wdpro.ma.support.banner;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "ctaConfig", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig$CtaConfig;", "throwable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/banner/MABannerConfig$CtaConfig;Ljava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getTitle", "getCtaConfig", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig$CtaConfig;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "CtaConfig", "ma-banner_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MABannerConfig {

    @Nullable
    private final CtaConfig ctaConfig;

    @NotNull
    private final String message;

    @Nullable
    private final Throwable throwable;

    @Nullable
    private final String title;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/MABannerConfig$CtaConfig;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withRetry", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "actionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(ZLkotlin/jvm/functions/Function1;)V", "getWithRetry", "()Z", "getActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ma-banner_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CtaConfig {

        @Nullable
        private final Function1<MABannerAction, Unit> actionListener;
        private final boolean withRetry;

        /* JADX WARN: Illegal instructions before constructor call */
        public CtaConfig() {
            Function1 function1 = null;
            this(false, function1, 3, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CtaConfig copy$default(CtaConfig ctaConfig, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                z = ctaConfig.withRetry;
            }
            if ((i & 2) != 0) {
                function1 = ctaConfig.actionListener;
            }
            return ctaConfig.copy(z, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getWithRetry() {
            return this.withRetry;
        }

        @Nullable
        public final Function1<MABannerAction, Unit> component2() {
            return this.actionListener;
        }

        @NotNull
        public final CtaConfig copy(boolean withRetry, @Nullable Function1<? super MABannerAction, Unit> actionListener) {
            return new CtaConfig(withRetry, actionListener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CtaConfig)) {
                return false;
            }
            CtaConfig ctaConfig = (CtaConfig) other;
            return this.withRetry == ctaConfig.withRetry && Intrinsics.areEqual(this.actionListener, ctaConfig.actionListener);
        }

        @Nullable
        public final Function1<MABannerAction, Unit> getActionListener() {
            return this.actionListener;
        }

        public final boolean getWithRetry() {
            return this.withRetry;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.withRetry) * 31;
            Function1<MABannerAction, Unit> function1 = this.actionListener;
            return iHashCode + (function1 == null ? 0 : function1.hashCode());
        }

        @NotNull
        public String toString() {
            return "CtaConfig(withRetry=" + this.withRetry + ", actionListener=" + this.actionListener + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CtaConfig(boolean z, @Nullable Function1<? super MABannerAction, Unit> function1) {
            this.withRetry = z;
            this.actionListener = function1;
        }

        public /* synthetic */ CtaConfig(boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : function1);
        }
    }

    public MABannerConfig(@NotNull String str, @Nullable String str2, @Nullable CtaConfig ctaConfig, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.message = str;
        this.title = str2;
        this.ctaConfig = ctaConfig;
        this.throwable = th;
    }

    public static /* synthetic */ MABannerConfig copy$default(MABannerConfig mABannerConfig, String str, String str2, CtaConfig ctaConfig, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mABannerConfig.message;
        }
        if ((i & 2) != 0) {
            str2 = mABannerConfig.title;
        }
        if ((i & 4) != 0) {
            ctaConfig = mABannerConfig.ctaConfig;
        }
        if ((i & 8) != 0) {
            th = mABannerConfig.throwable;
        }
        return mABannerConfig.copy(str, str2, ctaConfig, th);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CtaConfig getCtaConfig() {
        return this.ctaConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final MABannerConfig copy(@NotNull String message, @Nullable String title, @Nullable CtaConfig ctaConfig, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new MABannerConfig(message, title, ctaConfig, throwable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MABannerConfig)) {
            return false;
        }
        MABannerConfig mABannerConfig = (MABannerConfig) other;
        return Intrinsics.areEqual(this.message, mABannerConfig.message) && Intrinsics.areEqual(this.title, mABannerConfig.title) && Intrinsics.areEqual(this.ctaConfig, mABannerConfig.ctaConfig) && Intrinsics.areEqual(this.throwable, mABannerConfig.throwable);
    }

    @Nullable
    public final CtaConfig getCtaConfig() {
        return this.ctaConfig;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CtaConfig ctaConfig = this.ctaConfig;
        int iHashCode3 = (iHashCode2 + (ctaConfig == null ? 0 : ctaConfig.hashCode())) * 31;
        Throwable th = this.throwable;
        return iHashCode3 + (th != null ? th.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MABannerConfig(message=" + this.message + ", title=" + this.title + ", ctaConfig=" + this.ctaConfig + ", throwable=" + this.throwable + ")";
    }

    public /* synthetic */ MABannerConfig(String str, String str2, CtaConfig ctaConfig, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : ctaConfig, (i & 8) != 0 ? null : th);
    }
}

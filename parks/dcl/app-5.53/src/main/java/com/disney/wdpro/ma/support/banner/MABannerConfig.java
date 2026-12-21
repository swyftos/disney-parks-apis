package com.disney.wdpro.ma.support.banner;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MABannerModels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "", "", "message", "title", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig$CtaConfig;", "ctaConfig", "", "throwable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/banner/MABannerConfig$CtaConfig;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessage", "getTitle", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig$CtaConfig;", "getCtaConfig", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig$CtaConfig;", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "CtaConfig", "ma-banner_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MABannerConfig {
    private final CtaConfig ctaConfig;
    private final String message;
    private final Throwable throwable;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MABannerConfig)) {
            return false;
        }
        MABannerConfig mABannerConfig = (MABannerConfig) other;
        return Intrinsics.areEqual(this.message, mABannerConfig.message) && Intrinsics.areEqual(this.title, mABannerConfig.title) && Intrinsics.areEqual(this.ctaConfig, mABannerConfig.ctaConfig) && Intrinsics.areEqual(this.throwable, mABannerConfig.throwable);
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

    public String toString() {
        return "MABannerConfig(message=" + this.message + ", title=" + this.title + ", ctaConfig=" + this.ctaConfig + ", throwable=" + this.throwable + ")";
    }

    public MABannerConfig(String message, String str, CtaConfig ctaConfig, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.title = str;
        this.ctaConfig = ctaConfig;
        this.throwable = th;
    }

    public /* synthetic */ MABannerConfig(String str, String str2, CtaConfig ctaConfig, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : ctaConfig, (i & 8) != 0 ? null : th);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    public final CtaConfig getCtaConfig() {
        return this.ctaConfig;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    /* JADX INFO: compiled from: MABannerModels.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/MABannerConfig$CtaConfig;", "", "", "withRetry", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", "", "actionListener", "<init>", "(ZLkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getWithRetry", "()Z", "Lkotlin/jvm/functions/Function1;", "getActionListener", "()Lkotlin/jvm/functions/Function1;", "ma-banner_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class CtaConfig {
        private final Function1<MABannerAction, Unit> actionListener;
        private final boolean withRetry;

        /* JADX WARN: Multi-variable type inference failed */
        public CtaConfig() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CtaConfig)) {
                return false;
            }
            CtaConfig ctaConfig = (CtaConfig) other;
            return this.withRetry == ctaConfig.withRetry && Intrinsics.areEqual(this.actionListener, ctaConfig.actionListener);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.withRetry;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            Function1<MABannerAction, Unit> function1 = this.actionListener;
            return i + (function1 == null ? 0 : function1.hashCode());
        }

        public String toString() {
            return "CtaConfig(withRetry=" + this.withRetry + ", actionListener=" + this.actionListener + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CtaConfig(boolean z, Function1<? super MABannerAction, Unit> function1) {
            this.withRetry = z;
            this.actionListener = function1;
        }

        public /* synthetic */ CtaConfig(boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : function1);
        }

        public final boolean getWithRetry() {
            return this.withRetry;
        }

        public final Function1<MABannerAction, Unit> getActionListener() {
            return this.actionListener;
        }
    }
}

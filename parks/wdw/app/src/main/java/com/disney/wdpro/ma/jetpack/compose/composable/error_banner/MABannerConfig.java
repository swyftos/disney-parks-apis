package com.disney.wdpro.ma.jetpack.compose.composable.error_banner;

import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0002\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "title", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "getTitle", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "message", "getMessage", "shouldDismiss", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "getShouldDismiss", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "screenContentInteractive", _UrlKt.FRAGMENT_ENCODE_SET, "getScreenContentInteractive", "()Z", "onBackPress", "Lkotlin/Function0;", _UrlKt.FRAGMENT_ENCODE_SET, "getOnBackPress", "()Lkotlin/jvm/functions/Function0;", "BannerMessage", "BannerMessageWithCloseORRetry", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig$BannerMessage;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig$BannerMessageWithCloseORRetry;", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MABannerConfig {
    public static final int $stable = 0;

    public /* synthetic */ MABannerConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract MATextStyleConfig getMessage();

    @NotNull
    public abstract Function0<Unit> getOnBackPress();

    public abstract boolean getScreenContentInteractive();

    @NotNull
    public abstract Visibility getShouldDismiss();

    @NotNull
    public abstract MATextStyleConfig getTitle();

    private MABannerConfig() {
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig$BannerMessage;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "title", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "message", "shouldDismiss", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "screenContentInteractive", _UrlKt.FRAGMENT_ENCODE_SET, "onBackPress", "Lkotlin/Function0;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;ZLkotlin/jvm/functions/Function0;)V", "getTitle", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "getMessage", "getShouldDismiss", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "getScreenContentInteractive", "()Z", "getOnBackPress", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BannerMessage extends MABannerConfig {
        public static final int $stable = 8;

        @NotNull
        private final MATextStyleConfig message;

        @NotNull
        private final Function0<Unit> onBackPress;
        private final boolean screenContentInteractive;

        @NotNull
        private final Visibility shouldDismiss;

        @NotNull
        private final MATextStyleConfig title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BannerMessage(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull MATextStyleConfig mATextStyleConfig2, @NotNull Visibility visibility, boolean z, @NotNull Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "title");
            Intrinsics.checkNotNullParameter(mATextStyleConfig2, "message");
            Intrinsics.checkNotNullParameter(visibility, "shouldDismiss");
            Intrinsics.checkNotNullParameter(function0, "onBackPress");
            this.title = mATextStyleConfig;
            this.message = mATextStyleConfig2;
            this.shouldDismiss = visibility;
            this.screenContentInteractive = z;
            this.onBackPress = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BannerMessage copy$default(BannerMessage bannerMessage, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, Visibility visibility, boolean z, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                mATextStyleConfig = bannerMessage.title;
            }
            if ((i & 2) != 0) {
                mATextStyleConfig2 = bannerMessage.message;
            }
            if ((i & 4) != 0) {
                visibility = bannerMessage.shouldDismiss;
            }
            if ((i & 8) != 0) {
                z = bannerMessage.screenContentInteractive;
            }
            if ((i & 16) != 0) {
                function0 = bannerMessage.onBackPress;
            }
            Function0 function1 = function0;
            Visibility visibility2 = visibility;
            return bannerMessage.copy(mATextStyleConfig, mATextStyleConfig2, visibility2, z, function1);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MATextStyleConfig getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Visibility getShouldDismiss() {
            return this.shouldDismiss;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getScreenContentInteractive() {
            return this.screenContentInteractive;
        }

        @NotNull
        public final Function0<Unit> component5() {
            return this.onBackPress;
        }

        @NotNull
        public final BannerMessage copy(@NotNull MATextStyleConfig title, @NotNull MATextStyleConfig message, @NotNull Visibility shouldDismiss, boolean screenContentInteractive, @NotNull Function0<Unit> onBackPress) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(shouldDismiss, "shouldDismiss");
            Intrinsics.checkNotNullParameter(onBackPress, "onBackPress");
            return new BannerMessage(title, message, shouldDismiss, screenContentInteractive, onBackPress);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BannerMessage)) {
                return false;
            }
            BannerMessage bannerMessage = (BannerMessage) other;
            return Intrinsics.areEqual(this.title, bannerMessage.title) && Intrinsics.areEqual(this.message, bannerMessage.message) && Intrinsics.areEqual(this.shouldDismiss, bannerMessage.shouldDismiss) && this.screenContentInteractive == bannerMessage.screenContentInteractive && Intrinsics.areEqual(this.onBackPress, bannerMessage.onBackPress);
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        @NotNull
        public MATextStyleConfig getMessage() {
            return this.message;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        @NotNull
        public Function0<Unit> getOnBackPress() {
            return this.onBackPress;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        public boolean getScreenContentInteractive() {
            return this.screenContentInteractive;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        @NotNull
        public Visibility getShouldDismiss() {
            return this.shouldDismiss;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        @NotNull
        public MATextStyleConfig getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.shouldDismiss.hashCode()) * 31) + Boolean.hashCode(this.screenContentInteractive)) * 31) + this.onBackPress.hashCode();
        }

        @NotNull
        public String toString() {
            return "BannerMessage(title=" + this.title + ", message=" + this.message + ", shouldDismiss=" + this.shouldDismiss + ", screenContentInteractive=" + this.screenContentInteractive + ", onBackPress=" + this.onBackPress + ")";
        }

        public /* synthetic */ BannerMessage(MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, Visibility visibility, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new MATextStyleConfig(new TextWithAccessibility(_UrlKt.FRAGMENT_ENCODE_SET, (String) null, 2, (DefaultConstructorMarker) null), 0, null, null, 14, null) : mATextStyleConfig, mATextStyleConfig2, visibility, (i & 8) != 0 ? false : z, (i & 16) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.e
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            } : function0);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003Jc\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig$BannerMessageWithCloseORRetry;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "title", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "message", "shouldDismiss", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "screenContentInteractive", _UrlKt.FRAGMENT_ENCODE_SET, "close", "Lkotlin/Function0;", _UrlKt.FRAGMENT_ENCODE_SET, "retry", "onBackPress", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "getMessage", "getShouldDismiss", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "getScreenContentInteractive", "()Z", "getClose", "()Lkotlin/jvm/functions/Function0;", "getRetry", "getOnBackPress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BannerMessageWithCloseORRetry extends MABannerConfig {
        public static final int $stable = 8;

        @NotNull
        private final Function0<Unit> close;

        @NotNull
        private final MATextStyleConfig message;

        @NotNull
        private final Function0<Unit> onBackPress;

        @Nullable
        private final Function0<Unit> retry;
        private final boolean screenContentInteractive;

        @NotNull
        private final Visibility shouldDismiss;

        @NotNull
        private final MATextStyleConfig title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BannerMessageWithCloseORRetry(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull MATextStyleConfig mATextStyleConfig2, @NotNull Visibility visibility, boolean z, @NotNull Function0<Unit> function0, @Nullable Function0<Unit> function1, @NotNull Function0<Unit> function2) {
            super(null);
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "title");
            Intrinsics.checkNotNullParameter(mATextStyleConfig2, "message");
            Intrinsics.checkNotNullParameter(visibility, "shouldDismiss");
            Intrinsics.checkNotNullParameter(function0, "close");
            Intrinsics.checkNotNullParameter(function2, "onBackPress");
            this.title = mATextStyleConfig;
            this.message = mATextStyleConfig2;
            this.shouldDismiss = visibility;
            this.screenContentInteractive = z;
            this.close = function0;
            this.retry = function1;
            this.onBackPress = function2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BannerMessageWithCloseORRetry copy$default(BannerMessageWithCloseORRetry bannerMessageWithCloseORRetry, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, Visibility visibility, boolean z, Function0 function0, Function0 function1, Function0 function2, int i, Object obj) {
            if ((i & 1) != 0) {
                mATextStyleConfig = bannerMessageWithCloseORRetry.title;
            }
            if ((i & 2) != 0) {
                mATextStyleConfig2 = bannerMessageWithCloseORRetry.message;
            }
            if ((i & 4) != 0) {
                visibility = bannerMessageWithCloseORRetry.shouldDismiss;
            }
            if ((i & 8) != 0) {
                z = bannerMessageWithCloseORRetry.screenContentInteractive;
            }
            if ((i & 16) != 0) {
                function0 = bannerMessageWithCloseORRetry.close;
            }
            if ((i & 32) != 0) {
                function1 = bannerMessageWithCloseORRetry.retry;
            }
            if ((i & 64) != 0) {
                function2 = bannerMessageWithCloseORRetry.onBackPress;
            }
            Function0 function3 = function1;
            Function0 function4 = function2;
            Function0 function5 = function0;
            Visibility visibility2 = visibility;
            return bannerMessageWithCloseORRetry.copy(mATextStyleConfig, mATextStyleConfig2, visibility2, z, function5, function3, function4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MATextStyleConfig getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Visibility getShouldDismiss() {
            return this.shouldDismiss;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getScreenContentInteractive() {
            return this.screenContentInteractive;
        }

        @NotNull
        public final Function0<Unit> component5() {
            return this.close;
        }

        @Nullable
        public final Function0<Unit> component6() {
            return this.retry;
        }

        @NotNull
        public final Function0<Unit> component7() {
            return this.onBackPress;
        }

        @NotNull
        public final BannerMessageWithCloseORRetry copy(@NotNull MATextStyleConfig title, @NotNull MATextStyleConfig message, @NotNull Visibility shouldDismiss, boolean screenContentInteractive, @NotNull Function0<Unit> close, @Nullable Function0<Unit> retry, @NotNull Function0<Unit> onBackPress) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(shouldDismiss, "shouldDismiss");
            Intrinsics.checkNotNullParameter(close, "close");
            Intrinsics.checkNotNullParameter(onBackPress, "onBackPress");
            return new BannerMessageWithCloseORRetry(title, message, shouldDismiss, screenContentInteractive, close, retry, onBackPress);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BannerMessageWithCloseORRetry)) {
                return false;
            }
            BannerMessageWithCloseORRetry bannerMessageWithCloseORRetry = (BannerMessageWithCloseORRetry) other;
            return Intrinsics.areEqual(this.title, bannerMessageWithCloseORRetry.title) && Intrinsics.areEqual(this.message, bannerMessageWithCloseORRetry.message) && Intrinsics.areEqual(this.shouldDismiss, bannerMessageWithCloseORRetry.shouldDismiss) && this.screenContentInteractive == bannerMessageWithCloseORRetry.screenContentInteractive && Intrinsics.areEqual(this.close, bannerMessageWithCloseORRetry.close) && Intrinsics.areEqual(this.retry, bannerMessageWithCloseORRetry.retry) && Intrinsics.areEqual(this.onBackPress, bannerMessageWithCloseORRetry.onBackPress);
        }

        @NotNull
        public final Function0<Unit> getClose() {
            return this.close;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        @NotNull
        public MATextStyleConfig getMessage() {
            return this.message;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        @NotNull
        public Function0<Unit> getOnBackPress() {
            return this.onBackPress;
        }

        @Nullable
        public final Function0<Unit> getRetry() {
            return this.retry;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        public boolean getScreenContentInteractive() {
            return this.screenContentInteractive;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        @NotNull
        public Visibility getShouldDismiss() {
            return this.shouldDismiss;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig
        @NotNull
        public MATextStyleConfig getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.shouldDismiss.hashCode()) * 31) + Boolean.hashCode(this.screenContentInteractive)) * 31) + this.close.hashCode()) * 31;
            Function0<Unit> function0 = this.retry;
            return ((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31) + this.onBackPress.hashCode();
        }

        @NotNull
        public String toString() {
            return "BannerMessageWithCloseORRetry(title=" + this.title + ", message=" + this.message + ", shouldDismiss=" + this.shouldDismiss + ", screenContentInteractive=" + this.screenContentInteractive + ", close=" + this.close + ", retry=" + this.retry + ", onBackPress=" + this.onBackPress + ")";
        }

        public /* synthetic */ BannerMessageWithCloseORRetry(MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, Visibility visibility, boolean z, Function0 function0, Function0 function1, Function0 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new MATextStyleConfig(new TextWithAccessibility(_UrlKt.FRAGMENT_ENCODE_SET, (String) null, 2, (DefaultConstructorMarker) null), 0, null, null, 14, null) : mATextStyleConfig, mATextStyleConfig2, visibility, (i & 8) != 0 ? false : z, function0, (i & 32) != 0 ? null : function1, (i & 64) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.f
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            } : function2);
        }
    }
}

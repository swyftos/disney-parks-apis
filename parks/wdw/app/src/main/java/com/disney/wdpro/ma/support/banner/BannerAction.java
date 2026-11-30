package com.disney.wdpro.ma.support.banner;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.review.ReviewAndPurchaseAnalyticsHelper;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Deprecated(message = "Use the MA prefixed classes instead", replaceWith = @ReplaceWith(expression = "MABannerAction", imports = {"import com.disney.wdpro.ma.support.banner.MABannerAction"}))
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/BannerAction;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bannerTag", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getBannerTag", "()Ljava/lang/String;", ReviewAndPurchaseAnalyticsHelper.ACTION_DISMISS, "Retry", "Lcom/disney/wdpro/ma/support/banner/BannerAction$Dismiss;", "Lcom/disney/wdpro/ma/support/banner/BannerAction$Retry;", "ma-banner_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BannerAction {

    @Nullable
    private final String bannerTag;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/BannerAction$Dismiss;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "bannerTag", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "ma-banner_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dismiss extends BannerAction {
        public Dismiss(@Nullable String str) {
            super(str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/BannerAction$Retry;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "bannerTag", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "ma-banner_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Retry extends BannerAction {
        public Retry(@Nullable String str) {
            super(str, null);
        }
    }

    public /* synthetic */ BannerAction(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Nullable
    public final String getBannerTag() {
        return this.bannerTag;
    }

    private BannerAction(String str) {
        this.bannerTag = str;
    }
}

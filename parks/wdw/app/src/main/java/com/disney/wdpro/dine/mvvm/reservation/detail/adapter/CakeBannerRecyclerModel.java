package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "cakeImageContentDescription", "learnMoreButtonContentDescription", "learnMoreButtonUrl", "learnMoreButtonLabel", CBDineDetailConstants.SUBTITLE, CBDineDetailConstants.CALL_TO_ORDER_LABEL, CBDineDetailConstants.CALL_TO_ORDER_NUMBER, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getCakeImageContentDescription", "()Ljava/lang/String;", "getLearnMoreButtonContentDescription", "getLearnMoreButtonUrl", "getLearnMoreButtonLabel", "getSubtitle", "getCallToOrderLabel", "getCallToOrderNumber", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CakeBannerRecyclerModel implements com.disney.wdpro.commons.adapter.g {

    @Nullable
    private final String cakeImageContentDescription;

    @Nullable
    private final String callToOrderLabel;

    @Nullable
    private final String callToOrderNumber;

    @Nullable
    private final String learnMoreButtonContentDescription;

    @Nullable
    private final String learnMoreButtonLabel;

    @Nullable
    private final String learnMoreButtonUrl;

    @Nullable
    private final String subtitle;

    public CakeBannerRecyclerModel() {
        this(null, null, null, null, null, null, null, RecyclerViewConstants.IMAGE_ITEM, null);
    }

    @Nullable
    public final String getCakeImageContentDescription() {
        return this.cakeImageContentDescription;
    }

    @Nullable
    public final String getCallToOrderLabel() {
        return this.callToOrderLabel;
    }

    @Nullable
    public final String getCallToOrderNumber() {
        return this.callToOrderNumber;
    }

    @Nullable
    public final String getLearnMoreButtonContentDescription() {
        return this.learnMoreButtonContentDescription;
    }

    @Nullable
    public final String getLearnMoreButtonLabel() {
        return this.learnMoreButtonLabel;
    }

    @Nullable
    public final String getLearnMoreButtonUrl() {
        return this.learnMoreButtonUrl;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    public int getViewType() {
        return 504;
    }

    public CakeBannerRecyclerModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.cakeImageContentDescription = str;
        this.learnMoreButtonContentDescription = str2;
        this.learnMoreButtonUrl = str3;
        this.learnMoreButtonLabel = str4;
        this.subtitle = str5;
        this.callToOrderLabel = str6;
        this.callToOrderNumber = str7;
    }

    public /* synthetic */ CakeBannerRecyclerModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}

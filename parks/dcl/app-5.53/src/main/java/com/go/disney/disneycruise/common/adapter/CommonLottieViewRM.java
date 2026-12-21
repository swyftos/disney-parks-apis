package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CommonLottieViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u001a\u001a\u00020\tH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "path", "", "contentDescription", "withCloseButton", "", "url", "placeholder", "", "bottomMargin", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Integer;)V", "getPath", "()Ljava/lang/String;", "getContentDescription", "getWithCloseButton", "()Z", "setWithCloseButton", "(Z)V", "getUrl", "getPlaceholder", "()I", "getBottomMargin", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getViewType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonLottieViewRM implements RecyclerViewType {
    private final Integer bottomMargin;
    private final String contentDescription;
    private final String path;
    private final int placeholder;
    private final String url;
    private boolean withCloseButton;

    public CommonLottieViewRM() {
        this(null, null, false, null, 0, null, 63, null);
    }

    public int getViewType() {
        return 106;
    }

    public CommonLottieViewRM(String str, String str2, boolean z, String str3, int i, Integer num) {
        this.path = str;
        this.contentDescription = str2;
        this.withCloseButton = z;
        this.url = str3;
        this.placeholder = i;
        this.bottomMargin = num;
    }

    public /* synthetic */ CommonLottieViewRM(String str, String str2, boolean z, String str3, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : num);
    }

    public final String getPath() {
        return this.path;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final boolean getWithCloseButton() {
        return this.withCloseButton;
    }

    public final void setWithCloseButton(boolean z) {
        this.withCloseButton = z;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getPlaceholder() {
        return this.placeholder;
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }
}

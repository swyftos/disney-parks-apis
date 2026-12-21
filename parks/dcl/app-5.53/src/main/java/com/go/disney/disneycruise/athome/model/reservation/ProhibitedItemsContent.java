package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.RawJsonSerializer;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ProhibitedItemsContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/ProhibitedItemsContent;", "Lcom/go/disney/disneycruise/athome/model/reservation/Content;", "dashboardCard", "Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;", "acknowledgedCard", "reviewContent", "", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;Ljava/lang/String;)V", "getReviewContent", "()Ljava/lang/String;", "setReviewContent", "(Ljava/lang/String;)V", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ProhibitedItemsContent extends Content {
    public static final int $stable = 8;

    @JsonAdapter(RawJsonSerializer.class)
    private String reviewContent;

    public ProhibitedItemsContent() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ ProhibitedItemsContent(ContentCardDetail contentCardDetail, ContentCardDetail contentCardDetail2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentCardDetail, (i & 2) != 0 ? null : contentCardDetail2, (i & 4) != 0 ? null : str);
    }

    public final String getReviewContent() {
        return this.reviewContent;
    }

    public final void setReviewContent(String str) {
        this.reviewContent = str;
    }

    public ProhibitedItemsContent(ContentCardDetail contentCardDetail, ContentCardDetail contentCardDetail2, String str) {
        super(contentCardDetail, contentCardDetail2);
        this.reviewContent = str;
    }
}

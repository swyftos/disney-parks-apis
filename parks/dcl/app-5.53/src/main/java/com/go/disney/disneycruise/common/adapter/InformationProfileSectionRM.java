package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.vo.TextWithHyperlink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InformationProfileSectionRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/InformationProfileSectionRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/vo/TextWithHyperlink;", "updateProfileWithLink", "", "userLoggedAsText", "<init>", "(Lcom/go/disney/disneycruise/vo/TextWithHyperlink;Ljava/lang/String;)V", "", "getViewType", "()I", "Lcom/go/disney/disneycruise/vo/TextWithHyperlink;", "getUpdateProfileWithLink", "()Lcom/go/disney/disneycruise/vo/TextWithHyperlink;", "Ljava/lang/String;", "getUserLoggedAsText", "()Ljava/lang/String;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class InformationProfileSectionRM implements RecyclerViewType {
    private final TextWithHyperlink updateProfileWithLink;
    private final String userLoggedAsText;

    public int getViewType() {
        return 105;
    }

    public InformationProfileSectionRM(TextWithHyperlink textWithHyperlink, String str) {
        Intrinsics.checkNotNullParameter(textWithHyperlink, "updateProfileWithLink");
        Intrinsics.checkNotNullParameter(str, "userLoggedAsText");
        this.updateProfileWithLink = textWithHyperlink;
        this.userLoggedAsText = str;
    }

    public final String getUserLoggedAsText() {
        return this.userLoggedAsText;
    }
}

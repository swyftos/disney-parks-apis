package com.disney.wdpro.recommender.cms;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/cms/RecommenderCMSException;", "", "documentId", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderCMSException extends Throwable {

    @NotNull
    private final String documentId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommenderCMSException(@NotNull String str, @NotNull String str2) {
        super(str2);
        Intrinsics.checkNotNullParameter(str, "documentId");
        Intrinsics.checkNotNullParameter(str2, "message");
        this.documentId = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RecommenderCMSException(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            str2 = str + " not found";
        }
        this(str, str2);
    }
}

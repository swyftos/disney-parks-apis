package com.disney.wdpro.mmdp.data.dynamic_data;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDocumentFieldsNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "documentId", "", "fields", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpDocumentFieldsNotFoundException extends Exception {

    @NotNull
    private final String documentId;

    @NotNull
    private final String fields;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpDocumentFieldsNotFoundException(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        super(str3);
        Intrinsics.checkNotNullParameter(str, "documentId");
        Intrinsics.checkNotNullParameter(str2, "fields");
        Intrinsics.checkNotNullParameter(str3, "message");
        this.documentId = str;
        this.fields = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MmdpDocumentFieldsNotFoundException(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            str3 = "Required fields: " + str2 + " are not found in documentId: " + str;
        }
        this(str, str2, str3);
    }
}

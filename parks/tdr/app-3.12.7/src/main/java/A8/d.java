package A8;

import java.util.List;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5744t;
import p311xa.PriorityExceptionSelection;

/* JADX INFO: compiled from: TopPriorityExceptionMetadata.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\t\u001a\u0004\u0018\u00010\b2\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u00060\u0001j\u0002`\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\u0001j\u0002`\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exceptions", "", "", "errorTagsByException", "errorDetailsByException", "LA8/c;", "a", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)LA8/c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {
    public static final TopPriorityExceptionMetadata a(List<? extends Exception> exceptions, Map<Exception, String> errorTagsByException, Map<Exception, String> errorDetailsByException) {
        C4448t.f(exceptions, "exceptions");
        C4448t.f(errorTagsByException, "errorTagsByException");
        C4448t.f(errorDetailsByException, "errorDetailsByException");
        PriorityExceptionSelection priorityExceptionSelectionB = C5744t.b(exceptions);
        if (priorityExceptionSelectionB == null) {
            return null;
        }
        Exception exception = priorityExceptionSelectionB.getException();
        String str = errorTagsByException.get(priorityExceptionSelectionB.getMetadataSource());
        if (str == null) {
            str = "";
        }
        String str2 = errorDetailsByException.get(priorityExceptionSelectionB.getMetadataSource());
        return new TopPriorityExceptionMetadata(exception, str, str2 != null ? str2 : "");
    }
}

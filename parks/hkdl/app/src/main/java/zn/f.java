package zn;

import com.disney.id.android.lightbox.LightboxActivity;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\u0003\u001a\u001b\u0010\n\u001a\u00020\u00002\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", LightboxActivity.PAGE_EXTRA, "c", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/Error;", "Lkotlin/Error;", "error", "d", "(Ljava/lang/String;Ljava/lang/Error;)Ljava/lang/String;", "b", "a", "(Ljava/lang/Error;)Ljava/lang/String;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "commerce-hybrid-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@JvmName(name = "SalesChatSharedInformationUtil")
public final class f {
    private static final Gson gson = new Gson();

    private static final String a(Error error) {
        Gson gson2 = gson;
        ErrorInformation errorInformation = new ErrorInformation(error, null, 2, null);
        String json = gson2 == null ? gson2.toJson(errorInformation) : GsonInstrumentation.toJson(gson2, errorInformation);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    private static final String b(String str) {
        Gson gson2 = gson;
        PageId pageId = new PageId(new Lead(str, null, 2, null), null, 2, null);
        String json = gson2 == null ? gson2.toJson(pageId) : GsonInstrumentation.toJson(gson2, pageId);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static final String c(String str) {
        Intrinsics.checkNotNullParameter(str, LightboxActivity.PAGE_EXTRA);
        return CollectionsKt.listOf(b(str)).toString();
    }

    public static final String d(String str, Error error) {
        Intrinsics.checkNotNullParameter(str, LightboxActivity.PAGE_EXTRA);
        Intrinsics.checkNotNullParameter(error, "error");
        return CollectionsKt.listOf(new String[]{b(str), a(error)}).toString();
    }
}

package sd;

import com.adobe.marketing.mobile.Event;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\b\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/Event;", "", "g", "(Lcom/adobe/marketing/mobile/Event;)Z", "f", "e", "", "c", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/String;", "i", "h", "k", "", "j", "(Lcom/adobe/marketing/mobile/Event;)I", "", "", "a", "(Lcom/adobe/marketing/mobile/Event;)Ljava/util/Map;", "d", "b", "signal_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class a {
    private static final Map<String, Object> a(Event event) {
        if (event.o() == null) {
            return null;
        }
        return td.b.v(Object.class, event.o(), "triggeredconsequence", null);
    }

    private static final String b(Event event) {
        return td.b.q(a(event), "type", null);
    }

    public static final /* synthetic */ String c(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strQ = td.b.q(d(event), "contenttype", "");
        Intrinsics.checkNotNullExpressionValue(strQ, "optString(\n        this.…NT_TYPE,\n        \"\"\n    )");
        return strQ;
    }

    private static final Map<String, Object> d(Event event) {
        return td.b.v(Object.class, a(event), "detail", null);
    }

    public static final /* synthetic */ boolean e(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return Intrinsics.areEqual(b(event), "pii");
    }

    public static final /* synthetic */ boolean f(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return Intrinsics.areEqual(b(event), "url");
    }

    public static final /* synthetic */ boolean g(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return Intrinsics.areEqual(b(event), "pb");
    }

    public static final /* synthetic */ String h(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return td.b.q(d(event), "templatebody", null);
    }

    public static final /* synthetic */ String i(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return td.b.q(d(event), "templateurl", null);
    }

    public static final /* synthetic */ int j(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return td.b.o(d(event), "timeout", 0);
    }

    public static final /* synthetic */ String k(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return td.b.q(d(event), "url", null);
    }
}

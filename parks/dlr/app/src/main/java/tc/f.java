package tc;

import com.adobe.marketing.mobile.Event;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003\"\u001a\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\u0004\u0018\u00010\t*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\"\u001a\u0010\u0010\u001a\u0004\u0018\u00010\t*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\"\u001a\u0010\u0012\u001a\u0004\u0018\u00010\t*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b\"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00140\u0013*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"&\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/Event;", "", "g", "(Lcom/adobe/marketing/mobile/Event;)Z", "isRegisterEvent", "h", "isTrackClickEvent", "i", "isTrackReceiveEvent", "", "d", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/String;", "messageId", "b", "deliveryId", "c", "deviceToken", "f", "userKey", "", "", "a", "(Lcom/adobe/marketing/mobile/Event;)Ljava/util/Map;", "additionalParameters", "e", "trackingInfo", "campaignclassic_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class f {
    @NotNull
    public static final Map<String, Object> a(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        Map<String, Object> mapV = ae.b.v(Object.class, event.o(), "additionalparameters", null);
        if (mapV == null || mapV.isEmpty()) {
            return MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullExpressionValue(mapV, "{\n            additionalParameters\n        }");
        return mapV;
    }

    @Nullable
    public static final String b(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strQ = ae.b.q(e(event), "_dId", "");
        if (strQ == null || StringsKt.isBlank(strQ)) {
            return null;
        }
        return strQ;
    }

    @Nullable
    public static final String c(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strQ = ae.b.q(event.o(), "devicetoken", null);
        if (strQ == null || StringsKt.isBlank(strQ)) {
            return null;
        }
        return strQ;
    }

    @Nullable
    public static final String d(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strQ = ae.b.q(e(event), "_mId", "");
        if (strQ == null || StringsKt.isBlank(strQ)) {
            return null;
        }
        return strQ;
    }

    private static final Map<String, String> e(Event event) {
        return ae.b.s(event.o(), "trackinfo", null);
    }

    @Nullable
    public static final String f(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        String strQ = ae.b.q(event.o(), "userkey", null);
        if (strQ == null || StringsKt.isBlank(strQ)) {
            return null;
        }
        return strQ;
    }

    public static final boolean g(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return ae.b.l(event.o(), "registerdevice", false);
    }

    public static final boolean h(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return ae.b.l(event.o(), "trackclick", false);
    }

    public static final boolean i(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        return ae.b.l(event.o(), "trackreceive", false);
    }
}

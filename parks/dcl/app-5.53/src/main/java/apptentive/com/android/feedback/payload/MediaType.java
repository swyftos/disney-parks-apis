package apptentive.com.android.feedback.payload;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MediaType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J5\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/payload/MediaType;", "", "type", "", "subType", "parameters", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getParameters", "()Ljava/util/Map;", "getSubType", "()Ljava/lang/String;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MediaType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MediaType applicationJson = new MediaType("application", "json", MapsKt.mapOf(new Pair("charset", "UTF-8")));
    private static final MediaType applicationOctetStream = new MediaType("application", "octet-stream", null, 4, null);
    private final Map<String, String> parameters;
    private final String subType;
    private final String type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaType copy$default(MediaType mediaType, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mediaType.type;
        }
        if ((i & 2) != 0) {
            str2 = mediaType.subType;
        }
        if ((i & 4) != 0) {
            map = mediaType.parameters;
        }
        return mediaType.copy(str, str2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubType() {
        return this.subType;
    }

    public final Map<String, String> component3() {
        return this.parameters;
    }

    public final MediaType copy(String type, String subType, Map<String, String> parameters) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subType, "subType");
        return new MediaType(type, subType, parameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaType)) {
            return false;
        }
        MediaType mediaType = (MediaType) other;
        return Intrinsics.areEqual(this.type, mediaType.type) && Intrinsics.areEqual(this.subType, mediaType.subType) && Intrinsics.areEqual(this.parameters, mediaType.parameters);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.subType.hashCode()) * 31;
        Map<String, String> map = this.parameters;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public MediaType(String str, String str2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "subType");
        this.type = str;
        this.subType = str2;
        this.parameters = map;
    }

    public /* synthetic */ MediaType(String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : map);
    }

    public final String getType() {
        return this.type;
    }

    public final String getSubType() {
        return this.subType;
    }

    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    public String toString() {
        List<String> listMutableListOf = CollectionsKt.mutableListOf(new String[]{this.type + '/' + this.subType});
        Map<String, String> map = this.parameters;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                listMutableListOf.add(entry.getKey() + '=' + entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str : listMutableListOf) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ";", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: compiled from: MediaType.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/payload/MediaType$Companion;", "", "()V", "applicationJson", "Lapptentive/com/android/feedback/payload/MediaType;", "getApplicationJson", "()Lapptentive/com/android/feedback/payload/MediaType;", "applicationOctetStream", "getApplicationOctetStream", "multipartEncrypted", "boundary", "", "multipartMixed", "parse", "value", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MediaType parse(String value) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(value, "value");
            List listSplit$default = StringsKt.split$default(value, new String[]{";"}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt.split$default((CharSequence) CollectionsKt.first(listSplit$default), new String[]{"/"}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() != 2) {
                throw new IllegalArgumentException("Invalid value for media type: " + value);
            }
            if (listSplit$default.size() > 1) {
                linkedHashMap = new LinkedHashMap();
                for (String str : listSplit$default.subList(1, listSplit$default.size())) {
                    List listSplit$default3 = StringsKt.split$default(str, new String[]{"="}, false, 0, 6, (Object) null);
                    if (listSplit$default3.size() != 2) {
                        throw new IllegalArgumentException("Invalid parameter for media type: " + str);
                    }
                    linkedHashMap.put(listSplit$default3.get(0), listSplit$default3.get(1));
                }
            } else {
                linkedHashMap = null;
            }
            return new MediaType((String) listSplit$default2.get(0), (String) listSplit$default2.get(1), linkedHashMap);
        }

        public final MediaType getApplicationJson() {
            return MediaType.applicationJson;
        }

        public final MediaType getApplicationOctetStream() {
            return MediaType.applicationOctetStream;
        }

        public final MediaType multipartMixed(String boundary) {
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            return new MediaType("multipart", "mixed", MapsKt.mapOf(new Pair("boundary", boundary)));
        }

        public final MediaType multipartEncrypted(String boundary) {
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            return new MediaType("multipart", "encrypted", MapsKt.mapOf(new Pair("boundary", boundary)));
        }
    }
}

package com.disney.wdpro.friendsservices.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dlog.DLog;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SharePhotoPassClassificationType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0006\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;", "", "(Ljava/lang/String;I)V", "SHARE_MEDIA_DOWNLOAD", "SHARE_MEDIA_NONE", "UNKNOWN", "Companion", "SharePhotoPassClassificationTypeDeserializer", "friends-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum SharePhotoPassClassificationType {
    SHARE_MEDIA_DOWNLOAD,
    SHARE_MEDIA_NONE,
    UNKNOWN;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SharePhotoPassClassificationType.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType$SharePhotoPassClassificationTypeDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "friends-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class SharePhotoPassClassificationTypeDeserializer implements JsonDeserializer<SharePhotoPassClassificationType> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public SharePhotoPassClassificationType m1129deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            return SharePhotoPassClassificationType.INSTANCE.getSharePhotoPassClassificationType(json.getAsString());
        }
    }

    /* JADX INFO: compiled from: SharePhotoPassClassificationType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType$Companion;", "", "()V", "getSharePhotoPassClassificationType", "Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;", "sharePhotoPassClassification", "", "friends-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SharePhotoPassClassificationType getSharePhotoPassClassificationType(String sharePhotoPassClassification) {
            if (StringsKt.equals("SHARE_MEDIA_DOWNLOAD", sharePhotoPassClassification, true)) {
                return SharePhotoPassClassificationType.SHARE_MEDIA_DOWNLOAD;
            }
            if (StringsKt.equals("SHARE_MEDIA_NONE", sharePhotoPassClassification, true)) {
                return SharePhotoPassClassificationType.SHARE_MEDIA_NONE;
            }
            DLog.w("Unknown SharePhotoPassClassificationType : " + sharePhotoPassClassification, new Object[0]);
            return SharePhotoPassClassificationType.UNKNOWN;
        }
    }
}

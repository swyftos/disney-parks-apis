package com.twilio.conversations;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jivesoftware.smackx.muc.packet.MUCInitialPresence;

/* JADX INFO: compiled from: MediaCategory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/twilio/conversations/MediaCategory;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MEDIA", "BODY", "HISTORY", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaCategory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaCategory.kt\ncom/twilio/conversations/MediaCategory\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,28:1\n8578#2,2:29\n8838#2,4:31\n*S KotlinDebug\n*F\n+ 1 MediaCategory.kt\ncom/twilio/conversations/MediaCategory\n*L\n23#1:29,2\n23#1:31,4\n*E\n"})
public enum MediaCategory {
    MEDIA("media"),
    BODY("body"),
    HISTORY(MUCInitialPresence.History.ELEMENT);

    private static final Map<String, MediaCategory> map;
    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<MediaCategory> getEntries() {
        return $ENTRIES;
    }

    MediaCategory(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        MediaCategory[] mediaCategoryArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(mediaCategoryArrValues.length), 16));
        for (MediaCategory mediaCategory : mediaCategoryArrValues) {
            linkedHashMap.put(mediaCategory.value, mediaCategory);
        }
        map = linkedHashMap;
    }

    /* JADX INFO: compiled from: MediaCategory.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/twilio/conversations/MediaCategory$Companion;", "", "<init>", "()V", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "", "", "Lcom/twilio/conversations/MediaCategory;", "fromString", "value", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MediaCategory fromString(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            MediaCategory mediaCategory = (MediaCategory) MediaCategory.map.get(value);
            if (mediaCategory != null) {
                return mediaCategory;
            }
            throw new IllegalStateException(("Unknown MediaCategory: " + value).toString());
        }
    }
}

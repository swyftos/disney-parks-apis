package com.disney.wdpro.friendsservices.model;

import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "GroupClassificationTypeDeserializer", "a", "TRAVELLING_PARTY", "FRIENDS", "ARCHIVE", "TERTIARY", InternalSDKError.ErrorCodeNames.UNKNOWN, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum GroupClassificationType {
    TRAVELLING_PARTY,
    FRIENDS,
    ARCHIVE,
    TERTIARY,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/GroupClassificationType$GroupClassificationTypeDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "a", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GroupClassificationTypeDeserializer implements JsonDeserializer<GroupClassificationType> {
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupClassificationType deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Companion companion = GroupClassificationType.INSTANCE;
            String asString = json.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            return companion.a(asString);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.friendsservices.model.GroupClassificationType$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/GroupClassificationType$a;", "", "<init>", "()V", "", "groupClassification", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final GroupClassificationType a(String groupClassification) {
            Intrinsics.checkNotNullParameter(groupClassification, "groupClassification");
            if (StringsKt.equals("TRAVELLING_PARTY", groupClassification, true)) {
                return GroupClassificationType.TRAVELLING_PARTY;
            }
            if (StringsKt.equals("FRIENDS", groupClassification, true)) {
                return GroupClassificationType.FRIENDS;
            }
            if (StringsKt.equals("ARCHIVE", groupClassification, true)) {
                return GroupClassificationType.ARCHIVE;
            }
            return StringsKt.equals("TERTIARY", groupClassification, true) ? GroupClassificationType.TERTIARY : GroupClassificationType.UNKNOWN;
        }

        private Companion() {
        }
    }

    public static EnumEntries<GroupClassificationType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final GroupClassificationType getGroupClassificationType(String str) {
        return INSTANCE.a(str);
    }
}

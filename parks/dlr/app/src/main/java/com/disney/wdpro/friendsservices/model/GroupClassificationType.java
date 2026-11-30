package com.disney.wdpro.friendsservices.model;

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
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\t\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "TRAVELLING_PARTY", "FRIENDS", "ARCHIVE", "TERTIARY", "UNKNOWN", "GroupClassificationTypeDeserializer", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum GroupClassificationType {
    TRAVELLING_PARTY,
    FRIENDS,
    ARCHIVE,
    TERTIARY,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/GroupClassificationType$Companion;", StringUtils.EMPTY, "<init>", "()V", "getGroupClassificationType", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "groupClassification", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final GroupClassificationType getGroupClassificationType(@NotNull String groupClassification) {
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

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/GroupClassificationType$GroupClassificationTypeDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GroupClassificationTypeDeserializer implements JsonDeserializer<GroupClassificationType> {
        @NotNull
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public GroupClassificationType m17deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) throws JsonParseException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            Companion companion = GroupClassificationType.INSTANCE;
            String asString = json.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            return companion.getGroupClassificationType(asString);
        }
    }

    @NotNull
    public static EnumEntries<GroupClassificationType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    @NotNull
    public static final GroupClassificationType getGroupClassificationType(@NotNull String str) {
        return INSTANCE.getGroupClassificationType(str);
    }
}

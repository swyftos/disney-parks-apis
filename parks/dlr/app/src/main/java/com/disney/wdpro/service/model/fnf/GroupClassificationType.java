package com.disney.wdpro.service.model.fnf;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\t\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TRAVELLING_PARTY", "FRIENDS", "ARCHIVE", "TERTIARY", "UNKNOWN", "GroupClassificationTypeDeserializer", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/GroupClassificationType$Companion;", "", "<init>", "()V", "getGroupClassificationType", "Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "groupClassification", "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @NotNull
        public final GroupClassificationType getGroupClassificationType(@NotNull String groupClassification) {
            Intrinsics.checkNotNullParameter(groupClassification, "groupClassification");
            String upperCase = groupClassification.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            switch (upperCase.hashCode()) {
                case -392169390:
                    if (upperCase.equals("TERTIARY")) {
                        return GroupClassificationType.TERTIARY;
                    }
                    break;
                case -30118750:
                    if (upperCase.equals("ARCHIVE")) {
                        return GroupClassificationType.ARCHIVE;
                    }
                    break;
                case 117888373:
                    if (upperCase.equals("FRIENDS")) {
                        return GroupClassificationType.FRIENDS;
                    }
                    break;
                case 1386854359:
                    if (upperCase.equals("TRAVELLING_PARTY")) {
                        return GroupClassificationType.TRAVELLING_PARTY;
                    }
                    break;
            }
            throw new IllegalStateException("Unknown GroupClassificationType -> '" + groupClassification + "'");
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/GroupClassificationType$GroupClassificationTypeDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "<init>", "()V", "deserialize", "jsonElement", "Lcom/google/gson/JsonElement;", "arg1", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GroupClassificationTypeDeserializer implements JsonDeserializer<GroupClassificationType> {
        @NotNull
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public GroupClassificationType m72deserialize(@NotNull JsonElement jsonElement, @NotNull Type arg1, @NotNull JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(context, "context");
            Companion companion = GroupClassificationType.INSTANCE;
            String asString = jsonElement.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            return companion.getGroupClassificationType(asString);
        }
    }

    @NotNull
    public static EnumEntries<GroupClassificationType> getEntries() {
        return $ENTRIES;
    }
}

package com.disney.wdpro.service.model.fnf;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dlog.DLog;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupClassificationType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\b\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "", "(Ljava/lang/String;I)V", "TRAVELLING_PARTY", "FRIENDS", "ARCHIVE", "TERTIARY", "UNKNOWN", "Companion", "GroupClassificationTypeDeserializer", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum GroupClassificationType {
    TRAVELLING_PARTY,
    FRIENDS,
    ARCHIVE,
    TERTIARY,
    UNKNOWN;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: GroupClassificationType.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/GroupClassificationType$GroupClassificationTypeDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "()V", "deserialize", "jsonElement", "Lcom/google/gson/JsonElement;", "arg1", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class GroupClassificationTypeDeserializer implements JsonDeserializer<GroupClassificationType> {
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public GroupClassificationType m1168deserialize(JsonElement jsonElement, Type arg1, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(context, "context");
            Companion companion = GroupClassificationType.INSTANCE;
            String asString = jsonElement.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "jsonElement.asString");
            return companion.getGroupClassificationType(asString);
        }
    }

    /* JADX INFO: compiled from: GroupClassificationType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/GroupClassificationType$Companion;", "", "()V", "getGroupClassificationType", "Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "groupClassification", "", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final GroupClassificationType getGroupClassificationType(String groupClassification) {
            Intrinsics.checkNotNullParameter(groupClassification, "groupClassification");
            String upperCase = groupClassification.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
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
            DLog.e("Unknown GroupClassificationType -> '" + groupClassification + "'", new Object[0]);
            throw new IllegalStateException("Unknown GroupClassificationType -> '" + groupClassification + "'");
        }
    }
}

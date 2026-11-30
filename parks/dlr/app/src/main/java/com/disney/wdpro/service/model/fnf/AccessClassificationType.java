package com.disney.wdpro.service.model.fnf;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\t\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "", "<init>", "(Ljava/lang/String;I)V", "NO_ACCESS", "PLAN_VIEW_ALL", "PLAN_VIEW_SHARED", "PLAN_MANAGE_VIEW_ALL", "UNKNOWN", "AccessClassificationTypeDeserializer", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum AccessClassificationType {
    NO_ACCESS,
    PLAN_VIEW_ALL,
    PLAN_VIEW_SHARED,
    PLAN_MANAGE_VIEW_ALL,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/AccessClassificationType$AccessClassificationTypeDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "<init>", "()V", "deserialize", "jsonElement", "Lcom/google/gson/JsonElement;", "arg1", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AccessClassificationTypeDeserializer implements JsonDeserializer<AccessClassificationType> {
        @NotNull
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public AccessClassificationType m71deserialize(@NotNull JsonElement jsonElement, @NotNull Type arg1, @NotNull JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(context, "context");
            Companion companion = AccessClassificationType.INSTANCE;
            String asString = jsonElement.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            return companion.getAccessClassificationType(asString);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/AccessClassificationType$Companion;", "", "<init>", "()V", "getAccessClassificationType", "Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "accessClassification", "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        @NotNull
        public final AccessClassificationType getAccessClassificationType(@NotNull String accessClassification) {
            Intrinsics.checkNotNullParameter(accessClassification, "accessClassification");
            String upperCase = accessClassification.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            switch (upperCase.hashCode()) {
                case -1987661507:
                    if (upperCase.equals("PLAN_VIEW_ALL")) {
                        return AccessClassificationType.PLAN_VIEW_ALL;
                    }
                    break;
                case 801538857:
                    if (upperCase.equals("PLAN_VIEW_SHARED")) {
                        return AccessClassificationType.PLAN_VIEW_SHARED;
                    }
                    break;
                case 1107971435:
                    if (upperCase.equals("PLAN_MANAGE_VIEW_ALL")) {
                        return AccessClassificationType.PLAN_MANAGE_VIEW_ALL;
                    }
                    break;
                case 1333875106:
                    if (upperCase.equals("NO_ACCESS")) {
                        return AccessClassificationType.NO_ACCESS;
                    }
                    break;
            }
            throw new IllegalStateException("Unknown AccessClassificationType -> '" + accessClassification + "'");
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final AccessClassificationType getAccessClassificationType(@NotNull String str) {
        return INSTANCE.getAccessClassificationType(str);
    }

    @NotNull
    public static EnumEntries<AccessClassificationType> getEntries() {
        return $ENTRIES;
    }
}

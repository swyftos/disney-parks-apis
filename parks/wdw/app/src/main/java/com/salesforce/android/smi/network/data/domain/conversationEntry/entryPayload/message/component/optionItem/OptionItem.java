package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\f\rB\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\b\"\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "", "optionId", "", "parentMessageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOptionId", "()Ljava/lang/String;", "getParentMessageId", "setParentMessageId", "(Ljava/lang/String;)V", "SelectionsOptionItem", "TypedOptionItem", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$SelectionsOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OptionItem {

    @NotNull
    private final String optionId;

    @Nullable
    private transient String parentMessageId;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u000b\f\r\u000eB%\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "optionId", "", "parentMessageId", "itemType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ItemType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ItemType;)V", "getItemType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ItemType;", "TitleOptionItem", "ParticipantClientMenuOptionItem", "ExperienceTypeOptionItem", "ItemType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ExperienceTypeOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ParticipantClientMenuOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class TypedOptionItem extends OptionItem {

        @NotNull
        private final ItemType itemType;

        @JsonClass(generateAdapter = false)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "OptionItem", "TitleOptionItem", "ParticipantClientMenuOptionItem", "ExperienceTypeOptionItem", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public enum ItemType {
            OptionItem,
            TitleOptionItem,
            ParticipantClientMenuOptionItem,
            ExperienceTypeOptionItem;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<ItemType> getEntries() {
                return $ENTRIES;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ParticipantClientMenuOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "optionId", "", "parentMessageId", OTUXParamsKeys.OT_UX_TITLE, "optionValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getOptionValue", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ParticipantClientMenuOptionItem extends TypedOptionItem {

            @NotNull
            private final transient String optionValue;

            @NotNull
            private final String title;

            public /* synthetic */ ParticipantClientMenuOptionItem(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? str3 : str4);
            }

            @NotNull
            public final String getOptionValue() {
                return this.optionValue;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ParticipantClientMenuOptionItem(@Json(name = "optionIdentifier") @NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4) {
                super(str, str2, ItemType.ParticipantClientMenuOptionItem, null);
                Intrinsics.checkNotNullParameter(str, "optionId");
                Intrinsics.checkNotNullParameter(str3, OTUXParamsKeys.OT_UX_TITLE);
                Intrinsics.checkNotNullParameter(str4, "optionValue");
                this.title = str3;
                this.optionValue = str4;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "optionId", "", "parentMessageId", "titleItem", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;", "optionValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;)V", "getTitleItem", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;", "getOptionValue", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class TitleOptionItem extends TypedOptionItem {

            @NotNull
            private final transient TitleItem optionValue;

            @NotNull
            private final TitleItem titleItem;

            public /* synthetic */ TitleOptionItem(String str, String str2, TitleItem titleItem, TitleItem titleItem2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, titleItem, (i & 8) != 0 ? titleItem : titleItem2);
            }

            @NotNull
            public final TitleItem getOptionValue() {
                return this.optionValue;
            }

            @NotNull
            public final TitleItem getTitleItem() {
                return this.titleItem;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TitleOptionItem(@Json(name = "optionIdentifier") @NotNull String str, @Nullable String str2, @NotNull TitleItem titleItem, @NotNull TitleItem titleItem2) {
                super(str, str2, ItemType.TitleOptionItem, null);
                Intrinsics.checkNotNullParameter(str, "optionId");
                Intrinsics.checkNotNullParameter(titleItem, "titleItem");
                Intrinsics.checkNotNullParameter(titleItem2, "optionValue");
                this.titleItem = titleItem;
                this.optionValue = titleItem2;
            }
        }

        public /* synthetic */ TypedOptionItem(String str, String str2, ItemType itemType, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, itemType);
        }

        @NotNull
        public final ItemType getItemType() {
            return this.itemType;
        }

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B?\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\bj\u0002`\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\bj\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ExperienceTypeOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "optionId", "", "parentMessageId", "value", "", "values", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeValue;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/util/Map;)V", "getValue", "()Ljava/lang/Object;", "getValues", "()Ljava/util/Map;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ExperienceTypeOptionItem extends TypedOptionItem {

            @NotNull
            private final Object value;

            @NotNull
            private final Map<String, Object> values;

            public /* synthetic */ ExperienceTypeOptionItem(String str, String str2, Object obj, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, obj, (i & 8) != 0 ? MapsKt.mapOf(TuplesKt.to("value", obj)) : map);
            }

            @NotNull
            public final Object getValue() {
                return this.value;
            }

            @NotNull
            public final Map<String, Object> getValues() {
                return this.values;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExperienceTypeOptionItem(@Json(name = "optionIdentifier") @NotNull String str, @Nullable String str2, @NotNull Object obj, @NotNull Map<String, ? extends Object> map) {
                super(str, str2, ItemType.ExperienceTypeOptionItem, null);
                Intrinsics.checkNotNullParameter(str, "optionId");
                Intrinsics.checkNotNullParameter(obj, "value");
                Intrinsics.checkNotNullParameter(map, "values");
                this.value = obj;
                this.values = map;
            }
        }

        private TypedOptionItem(String str, String str2, ItemType itemType) {
            super(str, str2, null);
            this.itemType = itemType;
        }

        public /* synthetic */ TypedOptionItem(String str, String str2, ItemType itemType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, itemType, null);
        }
    }

    public /* synthetic */ OptionItem(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @NotNull
    public final String getOptionId() {
        return this.optionId;
    }

    @Nullable
    public final String getParentMessageId() {
        return this.parentMessageId;
    }

    public final void setParentMessageId(@Nullable String str) {
        this.parentMessageId = str;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$SelectionsOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "optionId", "", "parentEntryId", OTUXParamsKeys.OT_UX_TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SelectionsOptionItem extends OptionItem {

        @Nullable
        private final transient String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectionsOptionItem(@Json(name = "optionIdentifier") @NotNull String str, @Nullable String str2, @Nullable String str3) {
            super(str, str2, null);
            Intrinsics.checkNotNullParameter(str, "optionId");
            this.title = str3;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public /* synthetic */ SelectionsOptionItem(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    private OptionItem(String str, String str2) {
        this.optionId = str;
        this.parentMessageId = str2;
    }

    public /* synthetic */ OptionItem(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, null);
    }
}

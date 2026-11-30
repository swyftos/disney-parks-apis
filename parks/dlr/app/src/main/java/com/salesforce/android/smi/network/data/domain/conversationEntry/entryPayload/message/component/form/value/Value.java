package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value;

import android.net.Uri;
import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.squareup.moshi.g;
import com.squareup.moshi.i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym0.l;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00102\u00020\u0001:\t\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "", "valueType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;)V", "getValueType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "ValueType", "TextValue", "IntegerValue", "DoubleValue", "UrlValue", "DateValue", "DateTimeValue", "StructuredValue", "Companion", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$DateTimeValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$DateValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$DoubleValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$IntegerValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$StructuredValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$TextValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$UrlValue;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Value {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final ValueType valueType;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$Companion;", "", "<init>", "()V", "stringValueToResponseValue", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "value", "", "valueType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Value.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ValueType.values().length];
                try {
                    iArr[ValueType.TextValue.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ValueType.IntegerValue.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ValueType.DoubleValue.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ValueType.UrlValue.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ValueType.DateValue.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ValueType.DateTimeValue.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final Value stringValueToResponseValue(@Nullable String value, @Nullable ValueType valueType) {
            Integer intOrNull;
            Double doubleOrNull;
            switch (valueType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueType.ordinal()]) {
                case 1:
                    if (value != null) {
                        return new TextValue(value);
                    }
                    return null;
                case 2:
                    if (value == null || (intOrNull = StringsKt.toIntOrNull(value)) == null) {
                        return null;
                    }
                    return new IntegerValue(intOrNull.intValue());
                case 3:
                    if (value == null || (doubleOrNull = StringsKt.toDoubleOrNull(value)) == null) {
                        return null;
                    }
                    return new DoubleValue(doubleOrNull.doubleValue());
                case 4:
                    Uri uriD = l.a.d(value);
                    if (uriD != null) {
                        return new UrlValue(uriD);
                    }
                    return null;
                case 5:
                    if (value != null) {
                        return new DateValue(value);
                    }
                    return null;
                case 6:
                    if (value != null) {
                        return new DateTimeValue(value);
                    }
                    return null;
                default:
                    if (value != null) {
                        return new TextValue(value);
                    }
                    return null;
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$DateTimeValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "dateTimeValue", "", "<init>", "(Ljava/lang/String;)V", "getDateTimeValue", "()Ljava/lang/String;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DateTimeValue extends Value {

        @NotNull
        private final String dateTimeValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DateTimeValue(@NotNull String str) {
            super(ValueType.DateTimeValue, null);
            Intrinsics.checkNotNullParameter(str, "dateTimeValue");
            this.dateTimeValue = str;
        }

        @NotNull
        public final String getDateTimeValue() {
            return this.dateTimeValue;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$DateValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "dateValue", "", "<init>", "(Ljava/lang/String;)V", "getDateValue", "()Ljava/lang/String;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DateValue extends Value {

        @NotNull
        private final String dateValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DateValue(@NotNull String str) {
            super(ValueType.DateValue, null);
            Intrinsics.checkNotNullParameter(str, "dateValue");
            this.dateValue = str;
        }

        @NotNull
        public final String getDateValue() {
            return this.dateValue;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$DoubleValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "doubleValue", "", "<init>", "(D)V", "getDoubleValue", "()D", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DoubleValue extends Value {
        private final double doubleValue;

        public DoubleValue(double d) {
            super(ValueType.DoubleValue, null);
            this.doubleValue = d;
        }

        public final double getDoubleValue() {
            return this.doubleValue;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$IntegerValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "integerValue", "", "<init>", "(I)V", "getIntegerValue", "()I", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class IntegerValue extends Value {
        private final int integerValue;

        public IntegerValue(int i) {
            super(ValueType.IntegerValue, null);
            this.integerValue = i;
        }

        public final int getIntegerValue() {
            return this.integerValue;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\bR!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$StructuredValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "value", "", "", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeValue;", "<init>", "(Ljava/util/Map;)V", "getValue", "()Ljava/util/Map;", "internalValueType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "getInternalValueType$annotations", "()V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StructuredValue extends Value {

        @NotNull
        private ValueType internalValueType;

        @NotNull
        private final Map<String, Object> value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StructuredValue(@NotNull Map<String, ? extends Object> map) {
            super(ValueType.StructuredValue, null);
            Intrinsics.checkNotNullParameter(map, "value");
            this.value = map;
            this.internalValueType = getValueType();
        }

        @g(name = "valueType")
        private static /* synthetic */ void getInternalValueType$annotations() {
        }

        @NotNull
        public final Map<String, Object> getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$TextValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "textValue", "", "<init>", "(Ljava/lang/String;)V", "getTextValue", "()Ljava/lang/String;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TextValue extends Value {

        @NotNull
        private final String textValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextValue(@NotNull String str) {
            super(ValueType.TextValue, null);
            Intrinsics.checkNotNullParameter(str, "textValue");
            this.textValue = str;
        }

        @NotNull
        public final String getTextValue() {
            return this.textValue;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$UrlValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "urlValue", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUrlValue", "()Landroid/net/Uri;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UrlValue extends Value {

        @NotNull
        private final Uri urlValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UrlValue(@NotNull Uri uri) {
            super(ValueType.UrlValue, null);
            Intrinsics.checkNotNullParameter(uri, "urlValue");
            this.urlValue = uri;
        }

        @NotNull
        public final Uri getUrlValue() {
            return this.urlValue;
        }
    }

    @i(generateAdapter = BuildConfig.DEBUG)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "", "<init>", "(Ljava/lang/String;I)V", "TextValue", "IntegerValue", "DoubleValue", "UrlValue", "DateValue", "DateTimeValue", "StructuredValue", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ValueType {
        TextValue,
        IntegerValue,
        DoubleValue,
        UrlValue,
        DateValue,
        DateTimeValue,
        StructuredValue;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ValueType> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ Value(ValueType valueType, DefaultConstructorMarker defaultConstructorMarker) {
        this(valueType);
    }

    @NotNull
    public ValueType getValueType() {
        return this.valueType;
    }

    private Value(ValueType valueType) {
        this.valueType = valueType;
    }
}

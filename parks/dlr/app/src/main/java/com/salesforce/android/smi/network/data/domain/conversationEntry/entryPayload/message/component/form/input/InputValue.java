package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.Value;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.squareup.moshi.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B%\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "", "inputId", "", "inputlabel", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "inputValueType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;)V", "getInputId", "()Ljava/lang/String;", "getInputlabel", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "getInputValueType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "SingleInputValue", "SelectedOptionsInputValue", "InputValueType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$SelectedOptionsInputValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$SingleInputValue;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class InputValue {

    @NotNull
    private final String inputId;

    @NotNull
    private final InputValueType inputValueType;

    @Nullable
    private final TitleItem.DefaultTitleItem inputlabel;

    @i(generateAdapter = BuildConfig.DEBUG)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "", "<init>", "(Ljava/lang/String;I)V", "SingleInputValue", "SelectedOptionsInputValue", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum InputValueType {
        SingleInputValue,
        SelectedOptionsInputValue;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<InputValueType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$SelectedOptionsInputValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "inputId", "", "inputLabel", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "selectedOptions", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$SelectionsOptionItem;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Ljava/util/List;)V", "getSelectedOptions", "()Ljava/util/List;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SelectedOptionsInputValue extends InputValue {

        @NotNull
        private final List<OptionItem.SelectionsOptionItem> selectedOptions;

        public /* synthetic */ SelectedOptionsInputValue(String str, TitleItem.DefaultTitleItem defaultTitleItem, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : defaultTitleItem, list);
        }

        @NotNull
        public final List<OptionItem.SelectionsOptionItem> getSelectedOptions() {
            return this.selectedOptions;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectedOptionsInputValue(@NotNull String str, @Nullable TitleItem.DefaultTitleItem defaultTitleItem, @NotNull List<OptionItem.SelectionsOptionItem> list) {
            super(str, defaultTitleItem, InputValueType.SelectedOptionsInputValue, null);
            Intrinsics.checkNotNullParameter(str, "inputId");
            Intrinsics.checkNotNullParameter(list, "selectedOptions");
            this.selectedOptions = list;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$SingleInputValue;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "inputId", "", "inputLabel", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "value", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "displayValue", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;Ljava/lang/String;)V", "getValue", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "getDisplayValue", "()Ljava/lang/String;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SingleInputValue extends InputValue {

        @Nullable
        private final String displayValue;

        @NotNull
        private final Value value;

        public /* synthetic */ SingleInputValue(String str, TitleItem.DefaultTitleItem defaultTitleItem, Value value, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : defaultTitleItem, value, (i & 8) != 0 ? null : str2);
        }

        @Nullable
        public final String getDisplayValue() {
            return this.displayValue;
        }

        @NotNull
        public final Value getValue() {
            return this.value;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingleInputValue(@NotNull String str, @Nullable TitleItem.DefaultTitleItem defaultTitleItem, @NotNull Value value, @Nullable String str2) {
            super(str, defaultTitleItem, InputValueType.SingleInputValue, null);
            Intrinsics.checkNotNullParameter(str, "inputId");
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.displayValue = str2;
        }
    }

    public /* synthetic */ InputValue(String str, TitleItem.DefaultTitleItem defaultTitleItem, InputValueType inputValueType, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, defaultTitleItem, inputValueType);
    }

    @NotNull
    public final String getInputId() {
        return this.inputId;
    }

    @NotNull
    public final InputValueType getInputValueType() {
        return this.inputValueType;
    }

    @Nullable
    public final TitleItem.DefaultTitleItem getInputlabel() {
        return this.inputlabel;
    }

    private InputValue(String str, TitleItem.DefaultTitleItem defaultTitleItem, InputValueType inputValueType) {
        this.inputId = str;
        this.inputlabel = defaultTitleItem;
        this.inputValueType = inputValueType;
    }

    public /* synthetic */ InputValue(String str, TitleItem.DefaultTitleItem defaultTitleItem, InputValueType inputValueType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : defaultTitleItem, inputValueType, null);
    }
}

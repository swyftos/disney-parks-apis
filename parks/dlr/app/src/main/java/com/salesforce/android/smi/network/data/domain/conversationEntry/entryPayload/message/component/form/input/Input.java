package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.Value;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.squareup.moshi.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x4.f;
import ym0.l;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u001b\u001c\u001d\u001e\u001f !B9\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0004\"#$%¨\u0006&"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "", "id", "", "label", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "hintText", "required", "", "inputType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Ljava/lang/String;Ljava/lang/Boolean;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;)V", "getId", "()Ljava/lang/String;", "getLabel", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "getHintText", "getRequired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInputType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "asInputValue", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "validate", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "ValidationError", "InputValidationError", "SelectInput", "OptionPickerInput", "DatePickerInput", "TextInput", "InputType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$OptionPickerInput;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$SelectInput;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Input {

    @Nullable
    private final String hintText;

    @NotNull
    private final String id;

    @NotNull
    private final InputType inputType;

    @NotNull
    private final TitleItem.DefaultTitleItem label;

    @Nullable
    private final Boolean required;

    @i(generateAdapter = BuildConfig.DEBUG)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "", "<init>", "(Ljava/lang/String;I)V", "SelectInput", "OptionPickerInput", "DatePickerInput", "TextInput", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum InputType {
        SelectInput,
        OptionPickerInput,
        DatePickerInput,
        TextInput;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<InputType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputValidationError;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "", "<init>", "(Ljava/lang/String;I)V", "Required", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum InputValidationError implements ValidationError {
        Required;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<InputValidationError> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001eBG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$OptionPickerInput;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "id", "", "label", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "hintText", "required", "", "optionItems", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "selectedOptionIndex", "", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)V", "getOptionItems", "()Ljava/util/List;", "getSelectedOptionIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "value", "getValue", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "setValue", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;)V", "validate", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "asInputValue", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$SelectedOptionsInputValue;", "OptionPickerInputValidationError", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Input.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$OptionPickerInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n1#2:336\n*E\n"})
    public static final class OptionPickerInput extends Input {

        @NotNull
        private final List<OptionItem.TypedOptionItem.TitleOptionItem> optionItems;

        @Nullable
        private final Integer selectedOptionIndex;

        @Nullable
        private transient OptionItem.TypedOptionItem.TitleOptionItem value;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$OptionPickerInput$OptionPickerInputValidationError;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "", "<init>", "(Ljava/lang/String;I)V", "RequiredOneOrMore", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @Deprecated(message = "Only one option is allowed. See InputValidationError.Required")
        public enum OptionPickerInputValidationError implements ValidationError {
            RequiredOneOrMore;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<OptionPickerInputValidationError> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ OptionPickerInput(String str, TitleItem.DefaultTitleItem defaultTitleItem, String str2, Boolean bool, List list, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, defaultTitleItem, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? Boolean.FALSE : bool, list, num);
        }

        @NotNull
        public final List<OptionItem.TypedOptionItem.TitleOptionItem> getOptionItems() {
            return this.optionItems;
        }

        @Nullable
        public final Integer getSelectedOptionIndex() {
            return this.selectedOptionIndex;
        }

        @Nullable
        public final OptionItem.TypedOptionItem.TitleOptionItem getValue() {
            return this.value;
        }

        public final void setValue(@Nullable OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
            this.value = titleOptionItem;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input
        @Nullable
        public ValidationError validate() throws NoWhenBranchMatchedException {
            boolean z = Intrinsics.areEqual(getRequired(), Boolean.TRUE) && this.value == null;
            if (z) {
                return InputValidationError.Required;
            }
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            return null;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input
        @NotNull
        public InputValue.SelectedOptionsInputValue asInputValue() {
            List listEmptyList;
            String id = getId();
            TitleItem.DefaultTitleItem label = getLabel();
            OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem = this.value;
            if (titleOptionItem == null || (listEmptyList = CollectionsKt.listOf(new OptionItem.SelectionsOptionItem(titleOptionItem.getOptionId(), null, null, 6, null))) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new InputValue.SelectedOptionsInputValue(id, label, listEmptyList);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionPickerInput(@NotNull String str, @NotNull TitleItem.DefaultTitleItem defaultTitleItem, @Nullable String str2, @Nullable Boolean bool, @NotNull List<OptionItem.TypedOptionItem.TitleOptionItem> list, @Nullable Integer num) {
            super(str, defaultTitleItem, str2, bool, InputType.OptionPickerInput, null);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(defaultTitleItem, "label");
            Intrinsics.checkNotNullParameter(list, "optionItems");
            this.optionItems = list;
            this.selectedOptionIndex = num;
            this.value = num != null ? (OptionItem.TypedOptionItem.TitleOptionItem) CollectionsKt.getOrNull(list, num.intValue()) : null;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bBG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$SelectInput;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "id", "", "label", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "hintText", "required", "", "optionItems", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "multipleSelection", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Z)V", "getOptionItems", "()Ljava/util/List;", "getMultipleSelection", "()Z", "value", "getValue", "setValue", "(Ljava/util/List;)V", "validate", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "asInputValue", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$SelectedOptionsInputValue;", "SelectInputValidationError", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Input.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$SelectInput\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,335:1\n1563#2:336\n1634#2,3:337\n*S KotlinDebug\n*F\n+ 1 Input.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$SelectInput\n*L\n83#1:336\n83#1:337,3\n*E\n"})
    public static final class SelectInput extends Input {
        private final boolean multipleSelection;

        @NotNull
        private final List<OptionItem.TypedOptionItem.TitleOptionItem> optionItems;

        @NotNull
        private transient List<OptionItem.TypedOptionItem.TitleOptionItem> value;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$SelectInput$SelectInputValidationError;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "", "<init>", "(Ljava/lang/String;I)V", "RequiredOneOrMore", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public enum SelectInputValidationError implements ValidationError {
            RequiredOneOrMore;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<SelectInputValidationError> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ SelectInput(String str, TitleItem.DefaultTitleItem defaultTitleItem, String str2, Boolean bool, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, defaultTitleItem, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? Boolean.FALSE : bool, list, (i & 32) != 0 ? false : z);
        }

        public final boolean getMultipleSelection() {
            return this.multipleSelection;
        }

        @NotNull
        public final List<OptionItem.TypedOptionItem.TitleOptionItem> getOptionItems() {
            return this.optionItems;
        }

        @NotNull
        public final List<OptionItem.TypedOptionItem.TitleOptionItem> getValue() {
            return this.value;
        }

        public final void setValue(@NotNull List<OptionItem.TypedOptionItem.TitleOptionItem> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.value = list;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input
        @Nullable
        public ValidationError validate() throws NoWhenBranchMatchedException {
            boolean z = Intrinsics.areEqual(getRequired(), Boolean.TRUE) && this.value.isEmpty();
            if (z) {
                return SelectInputValidationError.RequiredOneOrMore;
            }
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            return null;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input
        @NotNull
        public InputValue.SelectedOptionsInputValue asInputValue() {
            String id = getId();
            TitleItem.DefaultTitleItem label = getLabel();
            List<OptionItem.TypedOptionItem.TitleOptionItem> list = this.value;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new OptionItem.SelectionsOptionItem(((OptionItem.TypedOptionItem.TitleOptionItem) it.next()).getOptionId(), null, null, 6, null));
            }
            return new InputValue.SelectedOptionsInputValue(id, label, arrayList);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectInput(@NotNull String str, @NotNull TitleItem.DefaultTitleItem defaultTitleItem, @Nullable String str2, @Nullable Boolean bool, @NotNull List<OptionItem.TypedOptionItem.TitleOptionItem> list, boolean z) {
            super(str, defaultTitleItem, str2, bool, InputType.SelectInput, null);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(defaultTitleItem, "label");
            Intrinsics.checkNotNullParameter(list, "optionItems");
            this.optionItems = list;
            this.multipleSelection = z;
            this.value = CollectionsKt.emptyList();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ValidationError {
    }

    public /* synthetic */ Input(String str, TitleItem.DefaultTitleItem defaultTitleItem, String str2, Boolean bool, InputType inputType, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, defaultTitleItem, str2, bool, inputType);
    }

    @Nullable
    public abstract InputValue asInputValue();

    @Nullable
    public final String getHintText() {
        return this.hintText;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final InputType getInputType() {
        return this.inputType;
    }

    @NotNull
    public final TitleItem.DefaultTitleItem getLabel() {
        return this.label;
    }

    @Nullable
    public final Boolean getRequired() {
        return this.required;
    }

    @Nullable
    public abstract ValidationError validate();

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\n\u0010 \u001a\u0004\u0018\u00010!H\u0016J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\n\u0010$\u001a\u0004\u0018\u00010%H\u0002R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0010¨\u0006'"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "id", "", "label", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "hintText", "required", "", "dateFormat", "startDate", "minimumDate", "maximumDate", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDateFormat", "()Ljava/lang/String;", "getStartDate", "getMinimumDate", "getMaximumDate", "value", "getValue", "setValue", "(Ljava/lang/String;)V", "isDateTimeValue", "()Z", "responseValueType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "getResponseValueType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "dateOrTimeFormat", "getDateOrTimeFormat", "validate", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "asInputValue", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "validateRequired", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputValidationError;", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Input.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n1#2:336\n*E\n"})
    public static final class DatePickerInput extends Input {

        @NotNull
        public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";

        @NotNull
        public static final String DEFAULT_DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm";

        @Nullable
        private final String dateFormat;

        @NotNull
        private final String dateOrTimeFormat;
        private final boolean isDateTimeValue;

        @Nullable
        private final String maximumDate;

        @Nullable
        private final String minimumDate;

        @NotNull
        private final Value.ValueType responseValueType;

        @Nullable
        private final String startDate;

        @Nullable
        private transient String value;

        public /* synthetic */ DatePickerInput(String str, TitleItem.DefaultTitleItem defaultTitleItem, String str2, Boolean bool, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, defaultTitleItem, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? Boolean.FALSE : bool, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final InputValidationError validateRequired() throws NoWhenBranchMatchedException {
            boolean z = Intrinsics.areEqual(getRequired(), Boolean.TRUE) && this.value == null;
            if (z) {
                return InputValidationError.Required;
            }
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            return null;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input
        @Nullable
        public InputValue asInputValue() {
            Value valueStringValueToResponseValue = Value.INSTANCE.stringValueToResponseValue(this.value, this.responseValueType);
            if (valueStringValueToResponseValue == null) {
                return null;
            }
            return new InputValue.SingleInputValue(getId(), getLabel(), valueStringValueToResponseValue, null, 8, null);
        }

        @Nullable
        public final String getDateFormat() {
            return this.dateFormat;
        }

        @NotNull
        public final String getDateOrTimeFormat() {
            return this.dateOrTimeFormat;
        }

        @Nullable
        public final String getMaximumDate() {
            return this.maximumDate;
        }

        @Nullable
        public final String getMinimumDate() {
            return this.minimumDate;
        }

        @NotNull
        public final Value.ValueType getResponseValueType() {
            return this.responseValueType;
        }

        @Nullable
        public final String getStartDate() {
            return this.startDate;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: isDateTimeValue, reason: from getter */
        public final boolean getIsDateTimeValue() {
            return this.isDateTimeValue;
        }

        public final void setValue(@Nullable String str) {
            this.value = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input
        @Nullable
        public ValidationError validate() {
            return validateRequired();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DatePickerInput(@NotNull String str, @NotNull TitleItem.DefaultTitleItem defaultTitleItem, @Nullable String str2, @Nullable Boolean bool, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) throws NoWhenBranchMatchedException {
            Value.ValueType valueType;
            String str7;
            super(str, defaultTitleItem, str2, bool, InputType.DatePickerInput, null);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(defaultTitleItem, "label");
            this.dateFormat = str3;
            this.startDate = str4;
            this.minimumDate = str5;
            this.maximumDate = str6;
            boolean z = false;
            if (str3 != null && new Regex(".*T$").matches(str3)) {
                z = true;
            }
            this.isDateTimeValue = z;
            if (z) {
                valueType = Value.ValueType.DateTimeValue;
            } else {
                valueType = Value.ValueType.DateValue;
            }
            this.responseValueType = valueType;
            if (str3 != null) {
                str7 = str3;
            } else if (z) {
                str7 = DEFAULT_DATE_TIME_FORMAT;
            } else if (!z) {
                str7 = DEFAULT_DATE_FORMAT;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            this.dateOrTimeFormat = str7;
        }
    }

    private Input(String str, TitleItem.DefaultTitleItem defaultTitleItem, String str2, Boolean bool, InputType inputType) {
        this.id = str;
        this.label = defaultTitleItem;
        this.hintText = str2;
        this.required = bool;
        this.inputType = inputType;
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00044567Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\n\u0010)\u001a\u0004\u0018\u00010*H\u0016J\n\u0010+\u001a\u0004\u0018\u00010,H\u0016J\n\u0010-\u001a\u0004\u0018\u00010.H\u0002J\n\u0010/\u001a\u0004\u0018\u000100H\u0002J\n\u00101\u001a\u0004\u0018\u000100H\u0002J\u0012\u00102\u001a\u0004\u0018\u0001002\u0006\u0010!\u001a\u00020\u0003H\u0002J\u0012\u00103\u001a\u0004\u0018\u0001002\u0006\u0010!\u001a\u00020\u0003H\u0002R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u00068"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "id", "", "label", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "hintText", "required", "", "textInputType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "placeholder", "prefixText", "maximumCharacterCount", "", "textContentType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "keyboardType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Ljava/lang/String;Ljava/lang/Boolean;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;)V", "getTextInputType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "getPlaceholder", "()Ljava/lang/String;", "getPrefixText", "getMaximumCharacterCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTextContentType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "getKeyboardType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "value", "getValue", "setValue", "(Ljava/lang/String;)V", "responseValueType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "getResponseValueType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "validate", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "asInputValue", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "validateRequired", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputValidationError;", "validateMaxCharacters", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputValidationError;", "validateContentType", "validateEmail", "validateURL", "TextInputValidationError", "TextInputType", "TextContentType", "TextKeyboardType", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Input.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n1#2:336\n*E\n"})
    public static final class TextInput extends Input {

        @Nullable
        private final TextKeyboardType keyboardType;

        @Nullable
        private final Integer maximumCharacterCount;

        @Nullable
        private final String placeholder;

        @Nullable
        private final String prefixText;

        @NotNull
        private final Value.ValueType responseValueType;

        @Nullable
        private final TextContentType textContentType;

        @Nullable
        private final TextInputType textInputType;

        @Nullable
        private transient String value;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "", "<init>", "(Ljava/lang/String;I)V", "Name", "NamePrefix", "GivenName", "MiddleName", "FamilyName", "NameSuffix", "Nickname", "JobTitle", "OrganizationName", "Location", "FullStreetAddress", "StreetAddressLine1", "StreetAddressLine2", "AddressCity", "AddressState", "AddressCityAndState", "Sublocality", "CountryName", "PostalCode", "TelephoneNumber", "EmailAddress", "URL", "CreditCardNumber", "Username", "Password", "NewPassword", "OneTimeCode", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public enum TextContentType {
            Name,
            NamePrefix,
            GivenName,
            MiddleName,
            FamilyName,
            NameSuffix,
            Nickname,
            JobTitle,
            OrganizationName,
            Location,
            FullStreetAddress,
            StreetAddressLine1,
            StreetAddressLine2,
            AddressCity,
            AddressState,
            AddressCityAndState,
            Sublocality,
            CountryName,
            PostalCode,
            TelephoneNumber,
            EmailAddress,
            URL,
            CreditCardNumber,
            Username,
            Password,
            NewPassword,
            OneTimeCode;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<TextContentType> getEntries() {
                return $ENTRIES;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "", "<init>", "(Ljava/lang/String;I)V", "Singleline", "Multiline", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public enum TextInputType {
            Singleline,
            Multiline;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<TextInputType> getEntries() {
                return $ENTRIES;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputValidationError;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "", "<init>", "(Ljava/lang/String;I)V", "MaxCharacters", "URL", "EmailAddress", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public enum TextInputValidationError implements ValidationError {
            MaxCharacters,
            URL,
            EmailAddress;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<TextInputValidationError> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Default' uses external variables
        	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
        	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
        	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
         */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "", "responseValueType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "<init>", "(Ljava/lang/String;ILcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;)V", "getResponseValueType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "Default", "AsciiCapable", "NumbersAndPunctuation", "URL", "NumberPad", "PhonePad", "NamePhonePad", "EmailAddress", "DecimalPad", "Twitter", "WebSearch", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class TextKeyboardType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ TextKeyboardType[] $VALUES;
            public static final TextKeyboardType AsciiCapable;
            public static final TextKeyboardType DecimalPad;
            public static final TextKeyboardType Default;
            public static final TextKeyboardType EmailAddress;
            public static final TextKeyboardType NamePhonePad;
            public static final TextKeyboardType NumberPad;
            public static final TextKeyboardType NumbersAndPunctuation;
            public static final TextKeyboardType PhonePad;
            public static final TextKeyboardType Twitter;
            public static final TextKeyboardType URL;
            public static final TextKeyboardType WebSearch;

            @NotNull
            private final Value.ValueType responseValueType;

            private static final /* synthetic */ TextKeyboardType[] $values() {
                return new TextKeyboardType[]{Default, AsciiCapable, NumbersAndPunctuation, URL, NumberPad, PhonePad, NamePhonePad, EmailAddress, DecimalPad, Twitter, WebSearch};
            }

            static {
                Value.ValueType valueType = Value.ValueType.TextValue;
                Default = new TextKeyboardType("Default", 0, valueType);
                AsciiCapable = new TextKeyboardType("AsciiCapable", 1, valueType);
                Value.ValueType valueType2 = Value.ValueType.DoubleValue;
                NumbersAndPunctuation = new TextKeyboardType("NumbersAndPunctuation", 2, valueType2);
                URL = new TextKeyboardType("URL", 3, Value.ValueType.UrlValue);
                NumberPad = new TextKeyboardType("NumberPad", 4, Value.ValueType.IntegerValue);
                PhonePad = new TextKeyboardType("PhonePad", 5, valueType);
                NamePhonePad = new TextKeyboardType("NamePhonePad", 6, valueType);
                EmailAddress = new TextKeyboardType("EmailAddress", 7, valueType);
                DecimalPad = new TextKeyboardType("DecimalPad", 8, valueType2);
                Twitter = new TextKeyboardType("Twitter", 9, valueType);
                WebSearch = new TextKeyboardType("WebSearch", 10, valueType);
                TextKeyboardType[] textKeyboardTypeArr$values = $values();
                $VALUES = textKeyboardTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(textKeyboardTypeArr$values);
            }

            private TextKeyboardType(String str, int i, Value.ValueType valueType) {
                super(str, i);
                this.responseValueType = valueType;
            }

            @NotNull
            public static EnumEntries<TextKeyboardType> getEntries() {
                return $ENTRIES;
            }

            public static TextKeyboardType valueOf(String str) {
                return (TextKeyboardType) Enum.valueOf(TextKeyboardType.class, str);
            }

            public static TextKeyboardType[] values() {
                return (TextKeyboardType[]) $VALUES.clone();
            }

            @NotNull
            public final Value.ValueType getResponseValueType() {
                return this.responseValueType;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TextContentType.values().length];
                try {
                    iArr[TextContentType.EmailAddress.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TextContentType.URL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ TextInput(String str, TitleItem.DefaultTitleItem defaultTitleItem, String str2, Boolean bool, TextInputType textInputType, String str3, String str4, Integer num, TextContentType textContentType, TextKeyboardType textKeyboardType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, defaultTitleItem, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? Boolean.FALSE : bool, (i & 16) != 0 ? TextInputType.Singleline : textInputType, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : textContentType, (i & 512) != 0 ? null : textKeyboardType);
        }

        private final TextInputValidationError validateContentType() {
            String str = this.value;
            if (str == null || StringsKt.isBlank(str)) {
                str = null;
            }
            if (str == null) {
                return null;
            }
            TextContentType textContentType = this.textContentType;
            int i = textContentType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[textContentType.ordinal()];
            if (i == 1) {
                return validateEmail(str);
            }
            if (i != 2) {
                return null;
            }
            return validateURL(str);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final TextInputValidationError validateEmail(String value) throws NoWhenBranchMatchedException {
            Pattern pattern = f.j;
            Intrinsics.checkNotNullExpressionValue(pattern, "EMAIL_ADDRESS");
            boolean zMatches = new Regex(pattern).matches(value);
            if (zMatches) {
                return null;
            }
            if (zMatches) {
                throw new NoWhenBranchMatchedException();
            }
            return TextInputValidationError.EmailAddress;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final TextInputValidationError validateMaxCharacters() throws NoWhenBranchMatchedException {
            Integer num = this.maximumCharacterCount;
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue();
            String str = this.value;
            boolean z = (str != null ? str.length() : 0) <= iIntValue;
            if (z) {
                return null;
            }
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            return TextInputValidationError.MaxCharacters;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final InputValidationError validateRequired() throws NoWhenBranchMatchedException {
            String str;
            boolean z = Intrinsics.areEqual(getRequired(), Boolean.TRUE) && ((str = this.value) == null || StringsKt.isBlank(str));
            if (z) {
                return InputValidationError.Required;
            }
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            return null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final TextInputValidationError validateURL(String value) throws NoWhenBranchMatchedException {
            boolean z = l.a.d(value) != null;
            if (z) {
                return null;
            }
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            return TextInputValidationError.URL;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input
        @Nullable
        public InputValue asInputValue() {
            Value valueStringValueToResponseValue = Value.INSTANCE.stringValueToResponseValue(this.value, this.responseValueType);
            if (valueStringValueToResponseValue == null) {
                return null;
            }
            return new InputValue.SingleInputValue(getId(), getLabel(), valueStringValueToResponseValue, null, 8, null);
        }

        @Nullable
        public final TextKeyboardType getKeyboardType() {
            return this.keyboardType;
        }

        @Nullable
        public final Integer getMaximumCharacterCount() {
            return this.maximumCharacterCount;
        }

        @Nullable
        public final String getPlaceholder() {
            return this.placeholder;
        }

        @Nullable
        public final String getPrefixText() {
            return this.prefixText;
        }

        @NotNull
        public final Value.ValueType getResponseValueType() {
            return this.responseValueType;
        }

        @Nullable
        public final TextContentType getTextContentType() {
            return this.textContentType;
        }

        @Nullable
        public final TextInputType getTextInputType() {
            return this.textInputType;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }

        public final void setValue(@Nullable String str) {
            this.value = str;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input
        @Nullable
        public ValidationError validate() throws NoWhenBranchMatchedException {
            InputValidationError inputValidationErrorValidateRequired = validateRequired();
            if (inputValidationErrorValidateRequired != null) {
                return inputValidationErrorValidateRequired;
            }
            TextInputValidationError textInputValidationErrorValidateMaxCharacters = validateMaxCharacters();
            return textInputValidationErrorValidateMaxCharacters != null ? textInputValidationErrorValidateMaxCharacters : validateContentType();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextInput(@NotNull String str, @NotNull TitleItem.DefaultTitleItem defaultTitleItem, @Nullable String str2, @Nullable Boolean bool, @Nullable TextInputType textInputType, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable TextContentType textContentType, @Nullable TextKeyboardType textKeyboardType) {
            Value.ValueType responseValueType;
            super(str, defaultTitleItem, str2, bool, InputType.TextInput, null);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(defaultTitleItem, "label");
            this.textInputType = textInputType;
            this.placeholder = str3;
            this.prefixText = str4;
            this.maximumCharacterCount = num;
            this.textContentType = textContentType;
            this.keyboardType = textKeyboardType;
            this.responseValueType = (textKeyboardType == null || (responseValueType = textKeyboardType.getResponseValueType()) == null) ? Value.ValueType.TextValue : responseValueType;
        }
    }

    public /* synthetic */ Input(String str, TitleItem.DefaultTitleItem defaultTitleItem, String str2, Boolean bool, InputType inputType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, defaultTitleItem, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? Boolean.FALSE : bool, inputType, null);
    }
}

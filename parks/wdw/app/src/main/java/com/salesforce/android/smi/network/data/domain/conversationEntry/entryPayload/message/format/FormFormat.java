package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.ConfirmSection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.squareup.moshi.JsonClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u000b\f\rJ\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H&J\b\u0010\t\u001a\u00020\nH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "validate", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "hasValidationErrors", "", "FormFormatType", "InputsFormat", "ExperienceTypeFormat", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$ExperienceTypeFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$InputsFormat;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FormFormat extends MessageFormat {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean hasValidationErrors(@NotNull FormFormat formFormat) {
            return !CollectionsKt.filterNotNull(formFormat.validate()).isEmpty();
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001c\u0010\u0004\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b0\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0005H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR'\u0010\u0004\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R2\u0010\u0013\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$ExperienceTypeFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "message", "", "inputs", "", "", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeValue;", "confirm", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/ConfirmSection;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/ConfirmSection;)V", "getMessage", "()Ljava/lang/String;", "getInputs", "()Ljava/util/List;", "getConfirm", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/ConfirmSection;", "value", "getValue", "setValue", "(Ljava/util/List;)V", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "validate", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ExperienceTypeFormat implements FormFormat {

        @Nullable
        private final ConfirmSection confirm;

        @NotNull
        private final FormFormatType formatType;

        @NotNull
        private final List<Map<String, Object>> inputs;

        @Nullable
        private final String message;

        @Nullable
        private List<? extends Map<String, ? extends Object>> value;

        /* JADX WARN: Multi-variable type inference failed */
        public ExperienceTypeFormat(@Nullable String str, @NotNull List<? extends Map<String, ? extends Object>> list, @Nullable ConfirmSection confirmSection) {
            Intrinsics.checkNotNullParameter(list, "inputs");
            this.message = str;
            this.inputs = list;
            this.confirm = confirmSection;
            this.formatType = FormFormatType.ExperienceType;
        }

        @Nullable
        public final ConfirmSection getConfirm() {
            return this.confirm;
        }

        @NotNull
        public final List<Map<String, Object>> getInputs() {
            return this.inputs;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final List<Map<String, Object>> getValue() {
            return this.value;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat
        public /* bridge */ boolean hasValidationErrors() {
            return DefaultImpls.hasValidationErrors(this);
        }

        public final void setValue(@Nullable List<? extends Map<String, ? extends Object>> list) {
            this.value = list;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat
        @NotNull
        public List<Input.ValidationError> validate() {
            return CollectionsKt.emptyList();
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
        @NotNull
        public FormFormatType getFormatType() {
            return this.formatType;
        }

        public /* synthetic */ ExperienceTypeFormat(String str, List list, ConfirmSection confirmSection, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, list, (i & 4) != 0 ? null : confirmSection);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u000b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", "", "scopedName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getScopedName", "()Ljava/lang/String;", "Inputs", "ExperienceType", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum FormFormatType implements MessageFormat.FormatType {
        Inputs("Inputs"),
        ExperienceType("FormExperienceType");


        @NotNull
        private final String scopedName;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType$Companion;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType$EnumValueTypeHelper;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "<init>", "()V", "enumValueOfOrNull", "name", "", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFormFormat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormFormat.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType$Companion\n+ 2 Generic.kt\ncom/salesforce/android/smi/common/internal/util/GenericKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 Generic.kt\ncom/salesforce/android/smi/common/internal/util/GenericKt$enumValueOfOrNull$1\n*L\n1#1,69:1\n14#2,5:70\n1400#3:75\n1401#3:77\n16#4:76\n*S KotlinDebug\n*F\n+ 1 FormFormat.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType$Companion\n*L\n22#1:70,5\n22#1:75\n22#1:77\n22#1:76\n*E\n"})
        public static final class Companion implements MessageFormat.FormatType.EnumValueTypeHelper<FormFormatType> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat.FormatType.EnumValueTypeHelper
            @Nullable
            public FormFormatType enumValueOfOrNull(@NotNull String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                for (FormFormatType formFormatType : FormFormatType.values()) {
                    if (StringsKt.equals(formFormatType.name(), name, false)) {
                        return formFormatType;
                    }
                }
                return null;
            }
        }

        FormFormatType(String str) {
            this.scopedName = str;
        }

        @NotNull
        public static EnumEntries<FormFormatType> getEntries() {
            return $ENTRIES;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat.FormatType
        @NotNull
        public String getScopedName() {
            return this.scopedName;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0006H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$InputsFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "formTitle", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "message", "sections", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;Ljava/util/List;)V", "getFormTitle", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$DefaultTitleItem;", "getMessage", "getSections", "()Ljava/util/List;", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$FormFormatType;", "validate", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFormFormat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormFormat.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$InputsFormat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,69:1\n1563#2:70\n1634#2,3:71\n*S KotlinDebug\n*F\n+ 1 FormFormat.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$InputsFormat\n*L\n46#1:70\n46#1:71,3\n*E\n"})
    public static final class InputsFormat implements FormFormat {

        @NotNull
        private final TitleItem.DefaultTitleItem formTitle;

        @NotNull
        private final FormFormatType formatType;

        @NotNull
        private final TitleItem.DefaultTitleItem message;

        @NotNull
        private final List<InputSection> sections;

        /* JADX WARN: Multi-variable type inference failed */
        public InputsFormat(@NotNull TitleItem.DefaultTitleItem defaultTitleItem, @NotNull TitleItem.DefaultTitleItem defaultTitleItem2, @NotNull List<? extends InputSection> list) {
            Intrinsics.checkNotNullParameter(defaultTitleItem, "formTitle");
            Intrinsics.checkNotNullParameter(defaultTitleItem2, "message");
            Intrinsics.checkNotNullParameter(list, "sections");
            this.formTitle = defaultTitleItem;
            this.message = defaultTitleItem2;
            this.sections = list;
            this.formatType = FormFormatType.Inputs;
        }

        @NotNull
        public final TitleItem.DefaultTitleItem getFormTitle() {
            return this.formTitle;
        }

        @NotNull
        public final TitleItem.DefaultTitleItem getMessage() {
            return this.message;
        }

        @NotNull
        public final List<InputSection> getSections() {
            return this.sections;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat
        public /* bridge */ boolean hasValidationErrors() {
            return DefaultImpls.hasValidationErrors(this);
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat
        @NotNull
        public List<Input.ValidationError> validate() {
            List<InputSection> list = this.sections;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InputSection) it.next()).validate());
            }
            return arrayList;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
        @NotNull
        public FormFormatType getFormatType() {
            return this.formatType;
        }
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
    @NotNull
    FormFormatType getFormatType();

    boolean hasValidationErrors();

    @NotNull
    List<Input.ValidationError> validate();
}

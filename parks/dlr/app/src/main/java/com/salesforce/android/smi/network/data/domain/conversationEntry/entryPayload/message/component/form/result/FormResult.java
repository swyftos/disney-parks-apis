package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.squareup.moshi.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult;", "", "resultType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;)V", "getResultType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "FormRecordsResult", "FormErrorResult", "FormResultType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormErrorResult;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormRecordsResult;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FormResult {

    @NotNull
    private final FormResultType resultType;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormErrorResult;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult;", "errors", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormError;", "<init>", "(Ljava/util/List;)V", "getErrors", "()Ljava/util/List;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FormErrorResult extends FormResult {

        @NotNull
        private final List<FormError> errors;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FormErrorResult(@NotNull List<FormError> list) {
            super(FormResultType.FormErrorResult, null);
            Intrinsics.checkNotNullParameter(list, "errors");
            this.errors = list;
        }

        @NotNull
        public final List<FormError> getErrors() {
            return this.errors;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormRecordsResult;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult;", "records", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/RecordResult;", "<init>", "(Ljava/util/List;)V", "getRecords", "()Ljava/util/List;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FormRecordsResult extends FormResult {

        @NotNull
        private final List<RecordResult> records;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FormRecordsResult(@NotNull List<RecordResult> list) {
            super(FormResultType.FormRecordsResult, null);
            Intrinsics.checkNotNullParameter(list, "records");
            this.records = list;
        }

        @NotNull
        public final List<RecordResult> getRecords() {
            return this.records;
        }
    }

    @i(generateAdapter = BuildConfig.DEBUG)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "", "<init>", "(Ljava/lang/String;I)V", "FormRecordsResult", "FormErrorResult", "FormInputsResponse", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum FormResultType {
        FormRecordsResult,
        FormErrorResult,
        FormInputsResponse;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<FormResultType> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ FormResult(FormResultType formResultType, DefaultConstructorMarker defaultConstructorMarker) {
        this(formResultType);
    }

    @NotNull
    public final FormResultType getResultType() {
        return this.resultType;
    }

    private FormResult(FormResultType formResultType) {
        this.resultType = formResultType;
    }
}

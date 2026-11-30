package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType;

import com.squareup.moshi.JsonClass;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse;", "", "responseType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "getResponseType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "ExperienceTypeResponseType", "ExperienceTypeChoicesResponseSelection", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeChoicesResponseSelection;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExperienceTypeChoicesResponse {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u001c\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00070\u0003¢\u0006\u0004\b\b\u0010\tR'\u0010\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeChoicesResponseSelection;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse;", "selectedValues", "", "", "", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeValue;", "<init>", "(Ljava/util/List;)V", "getSelectedValues", "()Ljava/util/List;", "responseType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "getResponseType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ExperienceTypeChoicesResponseSelection implements ExperienceTypeChoicesResponse {

        @NotNull
        private final ExperienceTypeResponseType responseType;

        @NotNull
        private final List<Map<String, Object>> selectedValues;

        /* JADX WARN: Multi-variable type inference failed */
        public ExperienceTypeChoicesResponseSelection(@NotNull List<? extends Map<String, ? extends Object>> list) {
            Intrinsics.checkNotNullParameter(list, "selectedValues");
            this.selectedValues = list;
            this.responseType = ExperienceTypeResponseType.ExperienceTypeChoicesResponseSelection;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType.ExperienceTypeChoicesResponse
        @NotNull
        public ExperienceTypeResponseType getResponseType() {
            return this.responseType;
        }

        @NotNull
        public final List<Map<String, Object>> getSelectedValues() {
            return this.selectedValues;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "", "<init>", "(Ljava/lang/String;I)V", "ExperienceTypeChoicesResponseSelection", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ExperienceTypeResponseType {
        ExperienceTypeChoicesResponseSelection;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ExperienceTypeResponseType> getEntries() {
            return $ENTRIES;
        }
    }

    @NotNull
    ExperienceTypeResponseType getResponseType();
}

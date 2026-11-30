package zh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputValue;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.Value;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u000f\u0010\u001d¨\u0006\u001e"}, d2 = {"Lzh0/f;", "", "", "parentEntryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "inputValueType", "inputValueId", "inputValueLabel", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "valueType", "value", "", "id", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;Ljava/lang/String;J)V", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "d", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue$InputValueType;", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "g", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value$ValueType;", "f", "J", "()J", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String parentEntryId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InputValue.InputValueType inputValueType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String inputValueId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final String inputValueLabel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final Value.ValueType valueType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final String value;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long id;

    public f(@NotNull String str, @NotNull InputValue.InputValueType inputValueType, @NotNull String str2, @Nullable String str3, @Nullable Value.ValueType valueType, @Nullable String str4, long j) {
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        Intrinsics.checkNotNullParameter(inputValueType, "inputValueType");
        Intrinsics.checkNotNullParameter(str2, "inputValueId");
        this.parentEntryId = str;
        this.inputValueType = inputValueType;
        this.inputValueId = str2;
        this.inputValueLabel = str3;
        this.valueType = valueType;
        this.value = str4;
        this.id = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getInputValueId() {
        return this.inputValueId;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getInputValueLabel() {
        return this.inputValueLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final InputValue.InputValueType getInputValueType() {
        return this.inputValueType;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Value.ValueType getValueType() {
        return this.valueType;
    }

    public /* synthetic */ f(String str, InputValue.InputValueType inputValueType, String str2, String str3, Value.ValueType valueType, String str4, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, inputValueType, str2, str3, valueType, str4, (i & 64) != 0 ? 0L : j);
    }
}

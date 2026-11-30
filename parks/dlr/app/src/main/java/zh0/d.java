package zh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vh0.DatabaseOptionItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lzh0/d;", "", "b", "a", "c", "Lzh0/d$a;", "Lzh0/d$b;", "Lzh0/d$c;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d {

    /* JADX INFO: renamed from: zh0.d$b, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b \u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b\u0019\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b!\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b\u001f\u0010+¨\u0006,"}, d2 = {"Lzh0/d$b;", "Lzh0/d;", "", "parentSectionId", "", "id", "label", "hintText", "", "required", "multipleSelection", "", "selectedOptionIndex", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "inputType", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/Integer;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "f", "()J", "b", "Ljava/lang/String;", "c", "d", "e", "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "Z", "()Z", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DatabaseSelectInput implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final long parentSectionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final String id;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final String label;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        private final String hintText;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        private final Boolean required;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final boolean multipleSelection;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        private final Integer selectedOptionIndex;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        private final Input.InputType inputType;

        /* JADX INFO: renamed from: zh0.d$b$a, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lzh0/d$b$a;", "", "Lzh0/d$b;", "base", "", "Lvh0/i;", "optionItems", "<init>", "(Lzh0/d$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lzh0/d$b;", "()Lzh0/d$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class DatabaseSelectInputWithRelated {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            private final DatabaseSelectInput base;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            private final List<DatabaseOptionItem> optionItems;

            public DatabaseSelectInputWithRelated(@NotNull DatabaseSelectInput databaseSelectInput, @NotNull List<DatabaseOptionItem> list) {
                Intrinsics.checkNotNullParameter(databaseSelectInput, "base");
                Intrinsics.checkNotNullParameter(list, "optionItems");
                this.base = databaseSelectInput;
                this.optionItems = list;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final DatabaseSelectInput getBase() {
                return this.base;
            }

            @NotNull
            public final List<DatabaseOptionItem> b() {
                return this.optionItems;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DatabaseSelectInputWithRelated)) {
                    return false;
                }
                DatabaseSelectInputWithRelated databaseSelectInputWithRelated = (DatabaseSelectInputWithRelated) other;
                return Intrinsics.areEqual(this.base, databaseSelectInputWithRelated.base) && Intrinsics.areEqual(this.optionItems, databaseSelectInputWithRelated.optionItems);
            }

            public int hashCode() {
                return (this.base.hashCode() * 31) + this.optionItems.hashCode();
            }

            @NotNull
            public String toString() {
                return "DatabaseSelectInputWithRelated(base=" + this.base + ", optionItems=" + this.optionItems + ")";
            }
        }

        public DatabaseSelectInput(long j, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Boolean bool, boolean z, @Nullable Integer num, @NotNull Input.InputType inputType) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "label");
            Intrinsics.checkNotNullParameter(inputType, "inputType");
            this.parentSectionId = j;
            this.id = str;
            this.label = str2;
            this.hintText = str3;
            this.required = bool;
            this.multipleSelection = z;
            this.selectedOptionIndex = num;
            this.inputType = inputType;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getHintText() {
            return this.hintText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public Input.InputType getInputType() {
            return this.inputType;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getMultipleSelection() {
            return this.multipleSelection;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DatabaseSelectInput)) {
                return false;
            }
            DatabaseSelectInput databaseSelectInput = (DatabaseSelectInput) other;
            return this.parentSectionId == databaseSelectInput.parentSectionId && Intrinsics.areEqual(this.id, databaseSelectInput.id) && Intrinsics.areEqual(this.label, databaseSelectInput.label) && Intrinsics.areEqual(this.hintText, databaseSelectInput.hintText) && Intrinsics.areEqual(this.required, databaseSelectInput.required) && this.multipleSelection == databaseSelectInput.multipleSelection && Intrinsics.areEqual(this.selectedOptionIndex, databaseSelectInput.selectedOptionIndex) && this.inputType == databaseSelectInput.inputType;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public long getParentSectionId() {
            return this.parentSectionId;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public Boolean getRequired() {
            return this.required;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final Integer getSelectedOptionIndex() {
            return this.selectedOptionIndex;
        }

        public int hashCode() {
            int iHashCode = ((((Long.hashCode(this.parentSectionId) * 31) + this.id.hashCode()) * 31) + this.label.hashCode()) * 31;
            String str = this.hintText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.required;
            int iHashCode3 = (((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.multipleSelection)) * 31;
            Integer num = this.selectedOptionIndex;
            return ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + this.inputType.hashCode();
        }

        @NotNull
        public String toString() {
            return "DatabaseSelectInput(parentSectionId=" + this.parentSectionId + ", id=" + this.id + ", label=" + this.label + ", hintText=" + this.hintText + ", required=" + this.required + ", multipleSelection=" + this.multipleSelection + ", selectedOptionIndex=" + this.selectedOptionIndex + ", inputType=" + this.inputType + ")";
        }

        public /* synthetic */ DatabaseSelectInput(long j, String str, String str2, String str3, Boolean bool, boolean z, Integer num, Input.InputType inputType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? Boolean.FALSE : bool, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : num, (i & 128) != 0 ? Input.InputType.SelectInput : inputType);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0012\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b \u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001b\u0010#¨\u0006$"}, d2 = {"Lzh0/d$a;", "Lzh0/d;", "", "parentSectionId", "", "id", "label", "hintText", "", "required", "dateFormat", "startDate", "minimumDate", "maximumDate", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "inputType", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;)V", "a", "J", "h", "()J", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "e", "d", "Ljava/lang/Boolean;", "i", "()Ljava/lang/Boolean;", "f", "g", "j", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long parentSectionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String id;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final String label;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        private final String hintText;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private final Boolean required;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private final String dateFormat;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        private final String startDate;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        private final String minimumDate;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Nullable
        private final String maximumDate;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        private final Input.InputType inputType;

        public a(long j, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @NotNull Input.InputType inputType) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "label");
            Intrinsics.checkNotNullParameter(inputType, "inputType");
            this.parentSectionId = j;
            this.id = str;
            this.label = str2;
            this.hintText = str3;
            this.required = bool;
            this.dateFormat = str4;
            this.startDate = str5;
            this.minimumDate = str6;
            this.maximumDate = str7;
            this.inputType = inputType;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDateFormat() {
            return this.dateFormat;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getHintText() {
            return this.hintText;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public Input.InputType getInputType() {
            return this.inputType;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public String getLabel() {
            return this.label;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getMaximumDate() {
            return this.maximumDate;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getMinimumDate() {
            return this.minimumDate;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public long getParentSectionId() {
            return this.parentSectionId;
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public Boolean getRequired() {
            return this.required;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getStartDate() {
            return this.startDate;
        }

        public /* synthetic */ a(long j, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, Input.InputType inputType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? Boolean.FALSE : bool, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? Input.InputType.DatePickerInput : inputType);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b)\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b%\u0010,R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b#\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b!\u00101R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u00102\u001a\u0004\b\u001f\u00103¨\u00064"}, d2 = {"Lzh0/d$c;", "Lzh0/d;", "", "parentSectionId", "", "id", "label", "hintText", "", "required", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "textInputType", "placeholder", "prefixText", "", "maximumCharacterCount", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "textContentType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "keyboardType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "inputType", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;)V", "a", "J", "g", "()J", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "e", "d", "Ljava/lang/Boolean;", "j", "()Ljava/lang/Boolean;", "f", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "l", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "h", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "k", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long parentSectionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String id;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final String label;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        private final String hintText;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private final Boolean required;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private final Input.TextInput.TextInputType textInputType;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        private final String placeholder;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        private final String prefixText;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Nullable
        private final Integer maximumCharacterCount;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        private final Input.TextInput.TextContentType textContentType;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @Nullable
        private final Input.TextInput.TextKeyboardType keyboardType;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @NotNull
        private final Input.InputType inputType;

        public c(long j, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable Input.TextInput.TextInputType textInputType, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Input.TextInput.TextContentType textContentType, @Nullable Input.TextInput.TextKeyboardType textKeyboardType, @NotNull Input.InputType inputType) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "label");
            Intrinsics.checkNotNullParameter(inputType, "inputType");
            this.parentSectionId = j;
            this.id = str;
            this.label = str2;
            this.hintText = str3;
            this.required = bool;
            this.textInputType = textInputType;
            this.placeholder = str4;
            this.prefixText = str5;
            this.maximumCharacterCount = num;
            this.textContentType = textContentType;
            this.keyboardType = textKeyboardType;
            this.inputType = inputType;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getHintText() {
            return this.hintText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public Input.InputType getInputType() {
            return this.inputType;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final Input.TextInput.TextKeyboardType getKeyboardType() {
            return this.keyboardType;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public String getLabel() {
            return this.label;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final Integer getMaximumCharacterCount() {
            return this.maximumCharacterCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public long getParentSectionId() {
            return this.parentSectionId;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getPrefixText() {
            return this.prefixText;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public Boolean getRequired() {
            return this.required;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final Input.TextInput.TextContentType getTextContentType() {
            return this.textContentType;
        }

        @Nullable
        /* JADX INFO: renamed from: l, reason: from getter */
        public final Input.TextInput.TextInputType getTextInputType() {
            return this.textInputType;
        }

        public /* synthetic */ c(long j, String str, String str2, String str3, Boolean bool, Input.TextInput.TextInputType textInputType, String str4, String str5, Integer num, Input.TextInput.TextContentType textContentType, Input.TextInput.TextKeyboardType textKeyboardType, Input.InputType inputType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? Boolean.FALSE : bool, textInputType, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : num, (i & 512) != 0 ? null : textContentType, (i & 1024) != 0 ? null : textKeyboardType, (i & 2048) != 0 ? Input.InputType.TextInput : inputType);
        }
    }
}

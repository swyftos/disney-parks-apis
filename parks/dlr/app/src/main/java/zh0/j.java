package zh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "", "parentEntryId", "Lzh0/i;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;Ljava/lang/String;)Lzh0/i;", "Lzh0/k;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SingleInputSection;", "b", "(Lzh0/k;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SingleInputSection;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[InputSection.SectionType.values().length];
            try {
                iArr[InputSection.SectionType.SingleInputSection.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final i a(@NotNull InputSection inputSection, @NotNull String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(inputSection, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        if (!(inputSection instanceof InputSection.SingleInputSection)) {
            throw new NoWhenBranchMatchedException();
        }
        InputSection.SingleInputSection singleInputSection = (InputSection.SingleInputSection) inputSection;
        return new i(str, singleInputSection.getNextSectionInputId(), singleInputSection.getSubmitForm(), null, 0L, 24, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public static final InputSection.SingleInputSection b(@NotNull DatabaseSingleInputSectionWithRelated databaseSingleInputSectionWithRelated) throws NoWhenBranchMatchedException {
        Input inputC;
        Intrinsics.checkNotNullParameter(databaseSingleInputSectionWithRelated, "<this>");
        if (a.a[databaseSingleInputSectionWithRelated.getBase().getSectionType().ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        d.DatabaseSelectInput.DatabaseSelectInputWithRelated selectInput = databaseSingleInputSectionWithRelated.getSelectInput();
        if (selectInput == null || (inputC = e.d(selectInput)) == null) {
            d.a datePickerInput = databaseSingleInputSectionWithRelated.getDatePickerInput();
            if (datePickerInput != null) {
                inputC = e.b(datePickerInput);
            } else {
                d.c textInput = databaseSingleInputSectionWithRelated.getTextInput();
                inputC = textInput != null ? e.c(textInput) : null;
            }
        }
        if (inputC != null) {
            return new InputSection.SingleInputSection(inputC, databaseSingleInputSectionWithRelated.getBase().getNextSectionInputId(), databaseSingleInputSectionWithRelated.getBase().getSubmitForm());
        }
        return null;
    }
}

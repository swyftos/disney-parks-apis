package zh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.ConfirmSection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "", "parentEntryId", "Lzh0/a;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;Ljava/lang/String;)Lzh0/a;", "Lzh0/c;", "b", "(Lzh0/c;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseFormInputs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseFormInputs.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/form/input/DatabaseFormInputsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1#2:76\n1#2:87\n1617#3,9:77\n1869#3:86\n1870#3:88\n1626#3:89\n*S KotlinDebug\n*F\n+ 1 DatabaseFormInputs.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/form/input/DatabaseFormInputsKt\n*L\n72#1:87\n72#1:77,9\n72#1:86\n72#1:88\n72#1:89\n*E\n"})
public final class b {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FormFormat.FormFormatType.values().length];
            try {
                iArr[FormFormat.FormFormatType.ExperienceType.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final zh0.a a(@NotNull FormFormat formFormat, @NotNull String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(formFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        if (formFormat instanceof FormFormat.InputsFormat) {
            FormFormat.InputsFormat inputsFormat = (FormFormat.InputsFormat) formFormat;
            return new zh0.a(str, inputsFormat.getFormTitle().getTitle(), inputsFormat.getMessage().getTitle(), null, null, FormFormat.FormFormatType.Inputs, 24, null);
        }
        if (!(formFormat instanceof FormFormat.ExperienceTypeFormat)) {
            throw new NoWhenBranchMatchedException();
        }
        FormFormat.ExperienceTypeFormat experienceTypeFormat = (FormFormat.ExperienceTypeFormat) formFormat;
        String message = experienceTypeFormat.getMessage();
        if (message == null) {
            message = "";
        }
        String str2 = message;
        ConfirmSection confirm = experienceTypeFormat.getConfirm();
        return new zh0.a(str, "", str2, experienceTypeFormat.getInputs(), confirm != null ? confirm.getMessage() : null, FormFormat.FormFormatType.ExperienceType);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final FormFormat b(@NotNull DatabaseFormInputsWithRelated databaseFormInputsWithRelated) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(databaseFormInputsWithRelated, "<this>");
        FormFormat.FormFormatType formFormatType = databaseFormInputsWithRelated.getBase().getCom.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl.TYPE java.lang.String();
        if ((formFormatType == null ? -1 : a.a[formFormatType.ordinal()]) == 1) {
            String message = databaseFormInputsWithRelated.getBase().getMessage();
            List<Map<String, Object>> listC = databaseFormInputsWithRelated.getBase().c();
            if (listC == null) {
                listC = CollectionsKt.emptyList();
            }
            String confirmMessage = databaseFormInputsWithRelated.getBase().getConfirmMessage();
            return new FormFormat.ExperienceTypeFormat(message, listC, confirmMessage != null ? new ConfirmSection(confirmMessage) : null);
        }
        TitleItem.DefaultTitleItem defaultTitleItem = new TitleItem.DefaultTitleItem(databaseFormInputsWithRelated.getBase().getFormTitle(), null, 2, null);
        TitleItem.DefaultTitleItem defaultTitleItem2 = new TitleItem.DefaultTitleItem(databaseFormInputsWithRelated.getBase().getMessage(), null, 2, null);
        List<DatabaseSingleInputSectionWithRelated> listB = databaseFormInputsWithRelated.b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            InputSection.SingleInputSection singleInputSectionB = j.b((DatabaseSingleInputSectionWithRelated) it.next());
            if (singleInputSectionB != null) {
                arrayList.add(singleInputSectionB);
            }
        }
        return new FormFormat.InputsFormat(defaultTitleItem, defaultTitleItem2, arrayList);
    }
}

package zh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import vh0.DatabaseOptionItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "", "parentSectionId", "Lzh0/d;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;J)Lzh0/d;", "Lzh0/d$b$a;", "d", "(Lzh0/d$b$a;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input;", "Lzh0/d$c;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;", "c", "(Lzh0/d$c;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput;", "Lzh0/d$a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;", "b", "(Lzh0/d$a;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$DatePickerInput;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseInput.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/form/input/DatabaseInputKt\n+ 2 DatabaseOptionItem.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseOptionItemKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n54#2:214\n55#2:218\n25#2,27:219\n56#2:247\n54#2:248\n55#2:252\n25#2,27:253\n56#2:281\n1563#3:215\n1634#3,2:216\n1636#3:246\n1563#3:249\n1634#3,2:250\n1636#3:280\n*S KotlinDebug\n*F\n+ 1 DatabaseInput.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/form/input/DatabaseInputKt\n*L\n173#1:214\n173#1:218\n173#1:219,27\n173#1:247\n182#1:248\n182#1:252\n182#1:253,27\n182#1:281\n173#1:215\n173#1:216,2\n173#1:246\n182#1:249\n182#1:250,2\n182#1:280\n*E\n"})
public final class e {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Input.InputType.values().length];
            try {
                iArr[Input.InputType.OptionPickerInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final d a(@NotNull Input input, long j) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(input, "<this>");
        if (input instanceof Input.SelectInput) {
            return new d.DatabaseSelectInput(j, input.getId(), input.getLabel().getTitle(), input.getHintText(), input.getRequired(), ((Input.SelectInput) input).getMultipleSelection(), null, null, 192, null);
        }
        if (input instanceof Input.TextInput) {
            Input.TextInput textInput = (Input.TextInput) input;
            return new d.c(j, input.getId(), input.getLabel().getTitle(), input.getHintText(), input.getRequired(), textInput.getTextInputType(), textInput.getPlaceholder(), textInput.getPrefixText(), textInput.getMaximumCharacterCount(), textInput.getTextContentType(), textInput.getKeyboardType(), null, 2048, null);
        }
        if (input instanceof Input.OptionPickerInput) {
            return new d.DatabaseSelectInput(j, input.getId(), input.getLabel().getTitle(), input.getHintText(), input.getRequired(), false, ((Input.OptionPickerInput) input).getSelectedOptionIndex(), Input.InputType.OptionPickerInput);
        }
        if (!(input instanceof Input.DatePickerInput)) {
            throw new NoWhenBranchMatchedException();
        }
        Input.DatePickerInput datePickerInput = (Input.DatePickerInput) input;
        return new d.a(j, input.getId(), input.getLabel().getTitle(), input.getHintText(), input.getRequired(), datePickerInput.getDateFormat(), datePickerInput.getStartDate(), datePickerInput.getMinimumDate(), datePickerInput.getMaximumDate(), null, 512, null);
    }

    @NotNull
    public static final Input.DatePickerInput b(@NotNull d.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return new Input.DatePickerInput(aVar.getId(), new TitleItem.DefaultTitleItem(aVar.getLabel(), null, 2, null), aVar.getHintText(), aVar.getRequired(), aVar.getDateFormat(), aVar.getStartDate(), aVar.getMinimumDate(), aVar.getMaximumDate());
    }

    @NotNull
    public static final Input.TextInput c(@NotNull d.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return new Input.TextInput(cVar.getId(), new TitleItem.DefaultTitleItem(cVar.getLabel(), null, 2, null), cVar.getHintText(), cVar.getRequired(), cVar.getTextInputType(), cVar.getPlaceholder(), cVar.getPrefixText(), cVar.getMaximumCharacterCount(), cVar.getTextContentType(), cVar.getKeyboardType());
    }

    @NotNull
    public static final Input d(@NotNull d.DatabaseSelectInput.DatabaseSelectInputWithRelated databaseSelectInputWithRelated) {
        Object titleOptionItem;
        Object participantClientMenuOptionItem;
        Map mapEmptyMap;
        Object titleOptionItem2;
        String str;
        int i;
        Object participantClientMenuOptionItem2;
        Map mapEmptyMap2;
        Intrinsics.checkNotNullParameter(databaseSelectInputWithRelated, "<this>");
        d.DatabaseSelectInput base = databaseSelectInputWithRelated.getBase();
        Class<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> cls = OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem.class;
        if (a.a[base.getInputType().ordinal()] != 1) {
            String id = base.getId();
            TitleItem.DefaultTitleItem defaultTitleItem = new TitleItem.DefaultTitleItem(base.getLabel(), null, 2, null);
            String hintText = base.getHintText();
            Boolean required = base.getRequired();
            List<DatabaseOptionItem> listB = databaseSelectInputWithRelated.b();
            String strValueOf = String.valueOf(databaseSelectInputWithRelated.getBase().getParentSectionId());
            List<DatabaseOptionItem> list = listB;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DatabaseOptionItem databaseOptionItem = (DatabaseOptionItem) it.next();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.TitleOptionItem.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(OptionItem.SelectionsOptionItem.class))) {
                    String optionId = databaseOptionItem.getOptionId();
                    String optionValue = databaseOptionItem.getOptionValue();
                    if (optionValue == null) {
                        optionValue = databaseOptionItem.getTitle();
                    }
                    titleOptionItem = new OptionItem.SelectionsOptionItem(optionId, strValueOf, optionValue);
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class))) {
                        List<Map<String, Object>> listA = databaseOptionItem.a();
                        if (listA == null || (mapEmptyMap = (Map) CollectionsKt.firstOrNull(listA)) == null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        participantClientMenuOptionItem = new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(databaseOptionItem.getOptionId(), strValueOf, mapEmptyMap, null, 8, null);
                    } else {
                        String str2 = strValueOf;
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                            String optionId2 = databaseOptionItem.getOptionId();
                            String title = databaseOptionItem.getTitle();
                            participantClientMenuOptionItem = new OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem(optionId2, str2, title == null ? "" : title, null, 8, null);
                            strValueOf = str2;
                        } else {
                            strValueOf = str2;
                            String optionId3 = databaseOptionItem.getOptionId();
                            String title2 = databaseOptionItem.getTitle();
                            if (title2 == null) {
                                title2 = "";
                            }
                            it = it;
                            id = id;
                            TitleItem.DefaultTitleItem defaultTitleItem2 = new TitleItem.DefaultTitleItem(title2, null, 2, null);
                            String optionValue2 = databaseOptionItem.getOptionValue();
                            titleOptionItem = new OptionItem.TypedOptionItem.TitleOptionItem(optionId3, strValueOf, defaultTitleItem2, new TitleItem.DefaultTitleItem((optionValue2 == null && (optionValue2 = databaseOptionItem.getTitle()) == null) ? "" : optionValue2, null, 2, null));
                        }
                        arrayList.add((OptionItem.TypedOptionItem.TitleOptionItem) titleOptionItem);
                        it = it;
                        id = id;
                    }
                    titleOptionItem = participantClientMenuOptionItem;
                }
                arrayList.add((OptionItem.TypedOptionItem.TitleOptionItem) titleOptionItem);
                it = it;
                id = id;
            }
            return new Input.SelectInput(id, defaultTitleItem, hintText, required, arrayList, base.getMultipleSelection());
        }
        String id2 = base.getId();
        TitleItem.DefaultTitleItem defaultTitleItem3 = new TitleItem.DefaultTitleItem(base.getLabel(), null, 2, null);
        String hintText2 = base.getHintText();
        Boolean required2 = base.getRequired();
        List<DatabaseOptionItem> listB2 = databaseSelectInputWithRelated.b();
        String strValueOf2 = String.valueOf(databaseSelectInputWithRelated.getBase().getParentSectionId());
        List<DatabaseOptionItem> list2 = listB2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            DatabaseOptionItem databaseOptionItem2 = (DatabaseOptionItem) it2.next();
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.TitleOptionItem.class);
            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(OptionItem.SelectionsOptionItem.class))) {
                String optionId4 = databaseOptionItem2.getOptionId();
                String optionValue3 = databaseOptionItem2.getOptionValue();
                if (optionValue3 == null) {
                    optionValue3 = databaseOptionItem2.getTitle();
                }
                titleOptionItem2 = new OptionItem.SelectionsOptionItem(optionId4, strValueOf2, optionValue3);
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class))) {
                    List<Map<String, Object>> listA2 = databaseOptionItem2.a();
                    if (listA2 == null || (mapEmptyMap2 = (Map) CollectionsKt.firstOrNull(listA2)) == null) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    }
                    participantClientMenuOptionItem2 = new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(databaseOptionItem2.getOptionId(), strValueOf2, mapEmptyMap2, null, 8, null);
                } else {
                    String str3 = strValueOf2;
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                        String optionId5 = databaseOptionItem2.getOptionId();
                        String title3 = databaseOptionItem2.getTitle();
                        participantClientMenuOptionItem2 = new OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem(optionId5, str3, title3 == null ? "" : title3, null, 8, null);
                        strValueOf2 = str3;
                    } else {
                        strValueOf2 = str3;
                        String optionId6 = databaseOptionItem2.getOptionId();
                        String title4 = databaseOptionItem2.getTitle();
                        base = base;
                        if (title4 == null) {
                            str = "";
                            i = 2;
                        } else {
                            str = title4;
                            i = 2;
                        }
                        TitleItem.DefaultTitleItem defaultTitleItem4 = new TitleItem.DefaultTitleItem(str, null, i, null);
                        String optionValue4 = databaseOptionItem2.getOptionValue();
                        titleOptionItem2 = new OptionItem.TypedOptionItem.TitleOptionItem(optionId6, strValueOf2, defaultTitleItem4, new TitleItem.DefaultTitleItem((optionValue4 == null && (optionValue4 = databaseOptionItem2.getTitle()) == null) ? "" : optionValue4, null, i, null));
                    }
                    arrayList2.add((OptionItem.TypedOptionItem.TitleOptionItem) titleOptionItem2);
                    it2 = it2;
                    cls = cls;
                    base = base;
                }
                titleOptionItem2 = participantClientMenuOptionItem2;
            }
            cls = cls;
            arrayList2.add((OptionItem.TypedOptionItem.TitleOptionItem) titleOptionItem2);
            it2 = it2;
            cls = cls;
            base = base;
        }
        return new Input.OptionPickerInput(id2, defaultTitleItem3, hintText2, required2, arrayList2, base.getSelectedOptionIndex());
    }
}

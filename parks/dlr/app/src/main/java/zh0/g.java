package zh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputValue;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.Value;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vh0.DatabaseOptionItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0001*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\n*\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;", "", "parentEntryId", "Lzh0/f;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputValue;Ljava/lang/String;)Lzh0/f;", "", "Lzh0/h;", "b", "(Ljava/util/List;)Ljava/util/List;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;)Ljava/lang/String;", "c", "(Lzh0/f;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/value/Value;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseInputValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseInputValue.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/form/input/DatabaseInputValueKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1617#2,9:116\n1869#2:125\n1563#2:127\n1634#2,3:128\n1870#2:132\n1626#2:133\n1#3:126\n1#3:131\n*S KotlinDebug\n*F\n+ 1 DatabaseInputValue.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/form/input/DatabaseInputValueKt\n*L\n79#1:116,9\n79#1:125\n94#1:127\n94#1:128,3\n79#1:132\n79#1:133\n79#1:131\n*E\n"})
public final class g {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[InputValue.InputValueType.values().length];
            try {
                iArr[InputValue.InputValueType.SingleInputValue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputValue.InputValueType.SelectedOptionsInputValue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final f a(@NotNull InputValue inputValue, @NotNull String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(inputValue, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        if (inputValue instanceof InputValue.SelectedOptionsInputValue) {
            InputValue.InputValueType inputValueType = inputValue.getInputValueType();
            String inputId = inputValue.getInputId();
            TitleItem.DefaultTitleItem inputlabel = inputValue.getInputlabel();
            return new f(str, inputValueType, inputId, inputlabel != null ? inputlabel.getTitle() : null, null, null, 0L, 64, null);
        }
        if (!(inputValue instanceof InputValue.SingleInputValue)) {
            throw new NoWhenBranchMatchedException();
        }
        InputValue.InputValueType inputValueType2 = inputValue.getInputValueType();
        String inputId2 = inputValue.getInputId();
        TitleItem.DefaultTitleItem inputlabel2 = inputValue.getInputlabel();
        InputValue.SingleInputValue singleInputValue = (InputValue.SingleInputValue) inputValue;
        return new f(str, inputValueType2, inputId2, inputlabel2 != null ? inputlabel2.getTitle() : null, singleInputValue.getValue().getValueType(), d(singleInputValue.getValue()), 0L, 64, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final List<InputValue> b(@Nullable List<h> list) throws NoWhenBranchMatchedException {
        Object selectedOptionsInputValue;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (h hVar : list) {
            int i = a.a[hVar.getBase().getInputValueType().ordinal()];
            InputValue.SingleInputValue singleInputValue = null;
            if (i == 1) {
                Value valueC = c(hVar.getBase());
                if (valueC != null) {
                    String inputValueId = hVar.getBase().getInputValueId();
                    String inputValueLabel = hVar.getBase().getInputValueLabel();
                    singleInputValue = new InputValue.SingleInputValue(inputValueId, inputValueLabel != null ? new TitleItem.DefaultTitleItem(inputValueLabel, null, 2, null) : null, valueC, null, 8, null);
                }
                selectedOptionsInputValue = singleInputValue;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                String inputValueId2 = hVar.getBase().getInputValueId();
                String inputValueLabel2 = hVar.getBase().getInputValueLabel();
                TitleItem.DefaultTitleItem defaultTitleItem = inputValueLabel2 != null ? new TitleItem.DefaultTitleItem(inputValueLabel2, null, 2, null) : null;
                List<DatabaseOptionItem> listB = hVar.b();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
                Iterator<T> it = listB.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new OptionItem.SelectionsOptionItem(((DatabaseOptionItem) it.next()).getOptionId(), null, null, 6, null));
                }
                selectedOptionsInputValue = new InputValue.SelectedOptionsInputValue(inputValueId2, defaultTitleItem, arrayList2);
            }
            if (selectedOptionsInputValue != null) {
                arrayList.add(selectedOptionsInputValue);
            }
        }
        return arrayList;
    }

    private static final Value c(f fVar) {
        return Value.INSTANCE.stringValueToResponseValue(fVar.getValue(), fVar.getValueType());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final String d(Value value) throws NoWhenBranchMatchedException {
        if (value instanceof Value.DateTimeValue) {
            return ((Value.DateTimeValue) value).getDateTimeValue();
        }
        if (value instanceof Value.DateValue) {
            return ((Value.DateValue) value).getDateValue();
        }
        if (value instanceof Value.DoubleValue) {
            return String.valueOf(((Value.DoubleValue) value).getDoubleValue());
        }
        if (value instanceof Value.IntegerValue) {
            return String.valueOf(((Value.IntegerValue) value).getIntegerValue());
        }
        if (value instanceof Value.TextValue) {
            return ((Value.TextValue) value).getTextValue();
        }
        if (value instanceof Value.UrlValue) {
            String string = ((Value.UrlValue) value).getUrlValue().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (value instanceof Value.StructuredValue) {
            return "";
        }
        throw new NoWhenBranchMatchedException();
    }
}

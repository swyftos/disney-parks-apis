package ih0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lih0/c;", "", "<init>", "()V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", EADetailsManagerImpl.TYPE, "", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;)Ljava/lang/String;", "value", "a", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormatTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormatTypeConverter.kt\ncom/salesforce/android/smi/database/room/converters/FormatTypeConverter\n+ 2 Generic.kt\ncom/salesforce/android/smi/common/internal/util/GenericKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,34:1\n14#2,5:35\n14#2,5:42\n14#2,5:49\n14#2,5:56\n14#2,5:63\n1400#3,2:40\n1400#3,2:47\n1400#3,2:54\n1400#3,2:61\n1400#3,2:68\n*S KotlinDebug\n*F\n+ 1 FormatTypeConverter.kt\ncom/salesforce/android/smi/database/room/converters/FormatTypeConverter\n*L\n27#1:35,5\n28#1:42,5\n29#1:49,5\n30#1:56,5\n31#1:63,5\n27#1:40,2\n28#1:47,2\n29#1:54,2\n30#1:61,2\n31#1:68,2\n*E\n"})
public final class c {

    @NotNull
    public static final c a = new c();

    private c() {
    }

    @JvmStatic
    @NotNull
    public static final MessageFormat.FormatType a(@NotNull String value) {
        FormResponseFormat.FormResponseFormatType formResponseFormatType;
        StaticContentFormat.StaticContentFormatType staticContentFormatType;
        ChoicesFormat.ChoicesFormatType choicesFormatType;
        ChoicesResponseFormat.ChoicesResponseFormatType choicesResponseFormatType;
        FormFormat.FormFormatType formFormatType;
        Intrinsics.checkNotNullParameter(value, "value");
        StaticContentFormat.StaticContentFormatType[] staticContentFormatTypeArrValues = StaticContentFormat.StaticContentFormatType.values();
        int length = staticContentFormatTypeArrValues.length;
        int i = 0;
        while (true) {
            formResponseFormatType = null;
            if (i >= length) {
                staticContentFormatType = null;
                break;
            }
            staticContentFormatType = staticContentFormatTypeArrValues[i];
            if (StringsKt.equals(staticContentFormatType.getScopedName(), value, false)) {
                break;
            }
            i++;
        }
        if (staticContentFormatType != null) {
            return staticContentFormatType;
        }
        ChoicesFormat.ChoicesFormatType[] choicesFormatTypeArrValues = ChoicesFormat.ChoicesFormatType.values();
        int length2 = choicesFormatTypeArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                choicesFormatType = null;
                break;
            }
            choicesFormatType = choicesFormatTypeArrValues[i2];
            if (StringsKt.equals(choicesFormatType.getScopedName(), value, false)) {
                break;
            }
            i2++;
        }
        if (choicesFormatType != null) {
            return choicesFormatType;
        }
        ChoicesResponseFormat.ChoicesResponseFormatType[] choicesResponseFormatTypeArrValues = ChoicesResponseFormat.ChoicesResponseFormatType.values();
        int length3 = choicesResponseFormatTypeArrValues.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                choicesResponseFormatType = null;
                break;
            }
            choicesResponseFormatType = choicesResponseFormatTypeArrValues[i3];
            if (StringsKt.equals(choicesResponseFormatType.getScopedName(), value, false)) {
                break;
            }
            i3++;
        }
        if (choicesResponseFormatType != null) {
            return choicesResponseFormatType;
        }
        FormFormat.FormFormatType[] formFormatTypeArrValues = FormFormat.FormFormatType.values();
        int length4 = formFormatTypeArrValues.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length4) {
                formFormatType = null;
                break;
            }
            formFormatType = formFormatTypeArrValues[i4];
            if (StringsKt.equals(formFormatType.getScopedName(), value, false)) {
                break;
            }
            i4++;
        }
        if (formFormatType != null) {
            return formFormatType;
        }
        for (FormResponseFormat.FormResponseFormatType formResponseFormatType2 : FormResponseFormat.FormResponseFormatType.values()) {
            if (StringsKt.equals(formResponseFormatType2.getScopedName(), value, false)) {
                formResponseFormatType = formResponseFormatType2;
                break;
            }
        }
        return formResponseFormatType != null ? formResponseFormatType : StaticContentFormat.StaticContentFormatType.Text;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmStatic
    @NotNull
    public static final String b(@NotNull MessageFormat.FormatType type) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        if (type instanceof ChoicesFormat.ChoicesFormatType) {
            return ((ChoicesFormat.ChoicesFormatType) type).getScopedName();
        }
        if (type instanceof ChoicesResponseFormat.ChoicesResponseFormatType) {
            return ((ChoicesResponseFormat.ChoicesResponseFormatType) type).getScopedName();
        }
        if (type instanceof StaticContentFormat.StaticContentFormatType) {
            return ((StaticContentFormat.StaticContentFormatType) type).getScopedName();
        }
        if (type instanceof FormFormat.FormFormatType) {
            return ((FormFormat.FormFormatType) type).getScopedName();
        }
        if (type instanceof FormResponseFormat.FormResponseFormatType) {
            return ((FormResponseFormat.FormResponseFormatType) type).getScopedName();
        }
        throw new NoWhenBranchMatchedException();
    }
}

package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Field.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¨\u0006\u0005"}, d2 = {"convertComplexValue", "", "value", "convertValue", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class FieldKt {

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Field.Type.values().length];
            try {
                iArr[Field.Type.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Field.Type.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Field.Type.Boolean.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Field.Type.DateTime.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Field.Type.Version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Field.Type.Any.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Object convertValue(Field field, Object obj) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(field, "<this>");
        Object objConvertComplexValue = convertComplexValue(obj);
        switch (WhenMappings.$EnumSwitchMapping$0[field.getType().ordinal()]) {
            case 1:
                Intrinsics.checkNotNull(objConvertComplexValue, "null cannot be cast to non-null type kotlin.String");
                return (String) objConvertComplexValue;
            case 2:
                Intrinsics.checkNotNull(objConvertComplexValue, "null cannot be cast to non-null type kotlin.Number");
                return (Number) objConvertComplexValue;
            case 3:
                Intrinsics.checkNotNull(objConvertComplexValue, "null cannot be cast to non-null type kotlin.Boolean");
                return (Boolean) objConvertComplexValue;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                if (objConvertComplexValue instanceof DateTime) {
                    return (DateTime) objConvertComplexValue;
                }
                if (objConvertComplexValue instanceof Double) {
                    return new DateTime(DateTime.INSTANCE.now().getSeconds() + ((Number) objConvertComplexValue).doubleValue());
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Illegal value for DateTime: ");
                sb.append(objConvertComplexValue);
                sb.append(" (");
                sb.append(objConvertComplexValue != null ? objConvertComplexValue.getClass().getSimpleName() : null);
                sb.append(')');
                throw new IllegalArgumentException(sb.toString());
            case 5:
                return objConvertComplexValue instanceof Version ? (Version) objConvertComplexValue : Version.INSTANCE.parse(String.valueOf(objConvertComplexValue));
            case 6:
                Intrinsics.checkNotNull(objConvertComplexValue, "null cannot be cast to non-null type kotlin.Any");
                return objConvertComplexValue;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final Object convertComplexValue(Object obj) {
        if (!(obj instanceof Map)) {
            return obj;
        }
        Map map = (Map) obj;
        Object obj2 = map.get("_type");
        if (obj2 != null) {
            if (Intrinsics.areEqual(obj2, "datetime")) {
                Object obj3 = map.get("sec");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Double");
                return new DateTime(((Double) obj3).doubleValue());
            }
            if (Intrinsics.areEqual(obj2, "version")) {
                return Version.INSTANCE.parse(String.valueOf(map.get("version")));
            }
            throw new IllegalArgumentException("Unknown complex type: " + obj2);
        }
        throw new IllegalArgumentException("Unexpected value: " + obj);
    }
}

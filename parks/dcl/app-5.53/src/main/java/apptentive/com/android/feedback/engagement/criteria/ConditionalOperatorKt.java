package apptentive.com.android.feedback.engagement.criteria;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConditionalOperator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0006\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\n"}, d2 = {"compare", "", "a", "", "b", "compareNumbers", "first", "", "second", "", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ConditionalOperatorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int compareNumbers(Number number, double d) {
        if ((number instanceof Double) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Float) || (number instanceof Short) || (number instanceof Byte)) {
            return Double.compare(number.doubleValue(), d);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int compare(Object obj, Object obj2) {
        if (!Intrinsics.areEqual(obj.getClass(), obj2.getClass())) {
            return 0;
        }
        Comparable comparable = obj instanceof Comparable ? (Comparable) obj : null;
        Comparable comparable2 = obj2 instanceof Comparable ? (Comparable) obj2 : null;
        if (comparable == null || comparable2 == null) {
            return 0;
        }
        return ((Comparable) obj).compareTo(obj2);
    }
}

package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.core.j;
import apptentive.com.android.feedback.model.InvocationData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\r2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0011J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006#"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/InvocationConverter;", "Lapptentive/com/android/core/j;", "Lapptentive/com/android/feedback/model/InvocationData;", "Lapptentive/com/android/feedback/engagement/criteria/Invocation;", "<init>", "()V", "", "", "", "source", "Lapptentive/com/android/feedback/engagement/criteria/InteractionCriteria;", "convertInteractionCriteria", "(Ljava/util/Map;)Lapptentive/com/android/feedback/engagement/criteria/InteractionCriteria;", "Lapptentive/com/android/feedback/engagement/criteria/Clause;", "convertClause", "(Ljava/util/Map;)Lapptentive/com/android/feedback/engagement/criteria/Clause;", "key", "(Ljava/lang/String;Ljava/lang/Object;)Lapptentive/com/android/feedback/engagement/criteria/Clause;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "field", "", "Lapptentive/com/android/feedback/engagement/criteria/ConditionalTest;", "convertConditionalTests", "(Lapptentive/com/android/feedback/engagement/criteria/Field;Ljava/lang/Object;)Ljava/util/List;", "value", "convertConditionalTest", "(Lapptentive/com/android/feedback/engagement/criteria/Field;Ljava/lang/String;Ljava/lang/Object;)Lapptentive/com/android/feedback/engagement/criteria/ConditionalTest;", "convertClauseChildren", "(Ljava/lang/Object;)Ljava/util/List;", "convert", "(Lapptentive/com/android/feedback/model/InvocationData;)Lapptentive/com/android/feedback/engagement/criteria/Invocation;", "and", "Ljava/lang/String;", "or", "not", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InvocationConverter implements j<InvocationData, Invocation> {

    @NotNull
    public static final InvocationConverter INSTANCE = new InvocationConverter();

    @NotNull
    private static final String and = "$and";

    @NotNull
    private static final String not = "$not";

    @NotNull
    private static final String or = "$or";

    private InvocationConverter() {
    }

    private final Clause convertClause(Map<String, ? extends Object> source) {
        return convertClause(and, source);
    }

    private final List<Clause> convertClauseChildren(Object source) {
        if (source instanceof List) {
            Iterable iterable = (Iterable) source;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (Object obj : iterable) {
                InvocationConverter invocationConverter = INSTANCE;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
                arrayList.add(invocationConverter.convertClause(and, obj));
            }
            return arrayList;
        }
        if (!(source instanceof Map)) {
            throw new IllegalArgumentException("Invalid source: " + source);
        }
        Map map = (Map) source;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            InvocationConverter invocationConverter2 = INSTANCE;
            Object key = entry.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
            Object value = entry.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Any");
            arrayList2.add(invocationConverter2.convertClause((String) key, value));
        }
        return arrayList2;
    }

    private final ConditionalTest convertConditionalTest(Field field, String key, Object value) {
        return new ConditionalTest(ConditionalOperator.INSTANCE.parse$apptentive_feedback_release(key), FieldKt.convertValue(field, value));
    }

    private final List<ConditionalTest> convertConditionalTests(Field field, Object source) {
        if (!(source instanceof Map)) {
            return CollectionsKt.listOf(new ConditionalTest(ConditionalOperator.INSTANCE.parse$apptentive_feedback_release("$eq"), FieldKt.convertValue(field, source)));
        }
        Map map = (Map) source;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            InvocationConverter invocationConverter = INSTANCE;
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(invocationConverter.convertConditionalTest(field, (String) key, value));
        }
        return arrayList;
    }

    private final InteractionCriteria convertInteractionCriteria(Map<String, ? extends Object> source) {
        return new InteractionClauseCriteria(convertClause(source));
    }

    private final Clause convertClause(String key, Object source) {
        int iHashCode = key.hashCode();
        if (iHashCode != 38151) {
            if (iHashCode != 1169203) {
                if (iHashCode == 1181743 && key.equals(not)) {
                    return new LogicalNotClause(convertClauseChildren(source));
                }
            } else if (key.equals(and)) {
                return new LogicalAndClause(convertClauseChildren(source));
            }
        } else if (key.equals(or)) {
            return new LogicalOrClause(convertClauseChildren(source));
        }
        Field field = Field.INSTANCE.parse(key);
        if (!(field instanceof Field.unknown)) {
            return new ConditionalClause(field, convertConditionalTests(field, source));
        }
        throw new IllegalArgumentException("Unknown field: " + ((Field.unknown) field).getPath());
    }

    @NotNull
    public Invocation convert(@NotNull InvocationData source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new Invocation(source.getInteractionId(), convertInteractionCriteria(source.getCriteria()));
    }
}

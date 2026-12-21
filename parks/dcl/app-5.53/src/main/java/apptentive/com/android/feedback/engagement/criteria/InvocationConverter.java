package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.core.Converter;
import apptentive.com.android.feedback.model.InvocationData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvocationConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000eH\u0002J\u001c\u0010\u000b\u001a\u00020\f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u000fH\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\n\u001a\u00020\u000eH\u0002J\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0002J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000eH\u0002J\u001c\u0010\u0018\u001a\u00020\u00192\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u000fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/InvocationConverter;", "Lapptentive/com/android/core/Converter;", "Lapptentive/com/android/feedback/model/InvocationData;", "Lapptentive/com/android/feedback/engagement/criteria/Invocation;", "()V", "and", "", "not", "or", "convert", "source", "convertClause", "Lapptentive/com/android/feedback/engagement/criteria/Clause;", "key", "", "", "convertClauseChildren", "", "convertConditionalTest", "Lapptentive/com/android/feedback/engagement/criteria/ConditionalTest;", "field", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "value", "convertConditionalTests", "convertInteractionCriteria", "Lapptentive/com/android/feedback/engagement/criteria/InteractionCriteria;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InvocationConverter implements Converter<InvocationData, Invocation> {
    public static final InvocationConverter INSTANCE = new InvocationConverter();
    private static final String and = "$and";
    private static final String not = "$not";
    private static final String or = "$or";

    private InvocationConverter() {
    }

    public Invocation convert(InvocationData source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new Invocation(source.getInteractionId(), convertInteractionCriteria(source.getCriteria()));
    }

    private final InteractionCriteria convertInteractionCriteria(Map<String, ? extends Object> source) {
        return new InteractionClauseCriteria(convertClause(source));
    }

    private final Clause convertClause(Map<String, ? extends Object> source) {
        return convertClause(and, source);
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
        if (field instanceof Field.unknown) {
            throw new IllegalArgumentException("Unknown field: " + ((Field.unknown) field).getPath());
        }
        return new ConditionalClause(field, convertConditionalTests(field, source));
    }

    private final List<ConditionalTest> convertConditionalTests(Field field, Object source) {
        if (source instanceof Map) {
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
        return CollectionsKt.listOf(new ConditionalTest(ConditionalOperator.INSTANCE.parse$apptentive_feedback_release("$eq"), FieldKt.convertValue(field, source)));
    }

    private final ConditionalTest convertConditionalTest(Field field, String key, Object value) {
        return new ConditionalTest(ConditionalOperator.INSTANCE.parse$apptentive_feedback_release(key), FieldKt.convertValue(field, value));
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
        if (source instanceof Map) {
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
        throw new IllegalArgumentException("Invalid source: " + source);
    }
}

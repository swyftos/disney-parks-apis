package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H&J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H&¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/ConditionalOperator;", "", "apply", "", "first", "second", "description", "", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ConditionalOperator {

    @NotNull
    public static final String AFTER = "$after";

    @NotNull
    public static final String BEFORE = "$before";

    @NotNull
    public static final String CONTAINS = "$contains";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String ENDS_WITH = "$ends_with";

    @NotNull
    public static final String EQ = "$eq";

    @NotNull
    public static final String EXISTS = "$exists";

    @NotNull
    public static final String GT = "$gt";

    @NotNull
    public static final String GTE = "$gte";

    @NotNull
    public static final String LT = "$lt";

    @NotNull
    public static final String LTE = "$lte";

    @NotNull
    public static final String NE = "$ne";

    @NotNull
    public static final String STARTS_WITH = "$starts_with";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b-\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0004H\u0000¢\u0006\u0002\b<J\u0012\u0010=\u001a\u00020\u00042\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0013R\u001b\u0010\u001c\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001d\u0010\u0013R\u001b\u0010\u001f\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b \u0010\u0013R\u001b\u0010\"\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b#\u0010\u0013R\u001b\u0010%\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0015\u001a\u0004\b&\u0010\u0013R\u001b\u0010(\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0015\u001a\u0004\b)\u0010\u0013R\u001b\u0010+\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0015\u001a\u0004\b,\u0010\u0013R\u001b\u0010.\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b/\u0010\u0013R\u001b\u00101\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u0015\u001a\u0004\b2\u0010\u0013R\u001b\u00104\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u0015\u001a\u0004\b5\u0010\u0013R\u001b\u00107\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u0015\u001a\u0004\b8\u0010\u0013¨\u0006>"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/ConditionalOperator$Companion;", "", "()V", "AFTER", "", "BEFORE", "CONTAINS", "ENDS_WITH", "EQ", "EXISTS", "GT", "GTE", "LT", "LTE", "NE", "STARTS_WITH", "after", "Lapptentive/com/android/feedback/engagement/criteria/ConditionalOperator;", "getAfter", "()Lapptentive/com/android/feedback/engagement/criteria/ConditionalOperator;", "after$delegate", "Lkotlin/Lazy;", "before", "getBefore", "before$delegate", "contains", "getContains", "contains$delegate", "ends_with", "getEnds_with", "ends_with$delegate", "eq", "getEq", "eq$delegate", "exists", "getExists", "exists$delegate", "gt", "getGt", "gt$delegate", "gte", "getGte", "gte$delegate", "lt", "getLt", "lt$delegate", "lte", "getLte", "lte$delegate", "ne", "getNe", "ne$delegate", "starts_with", "getStarts_with", "starts_with$delegate", "unknown", "getUnknown", "unknown$delegate", "parse", "value", "parse$apptentive_feedback_release", "toPrettyDate", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @NotNull
        public static final String AFTER = "$after";

        @NotNull
        public static final String BEFORE = "$before";

        @NotNull
        public static final String CONTAINS = "$contains";

        @NotNull
        public static final String ENDS_WITH = "$ends_with";

        @NotNull
        public static final String EQ = "$eq";

        @NotNull
        public static final String EXISTS = "$exists";

        @NotNull
        public static final String GT = "$gt";

        @NotNull
        public static final String GTE = "$gte";

        @NotNull
        public static final String LT = "$lt";

        @NotNull
        public static final String LTE = "$lte";

        @NotNull
        public static final String NE = "$ne";

        @NotNull
        public static final String STARTS_WITH = "$starts_with";
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* JADX INFO: renamed from: exists$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$exists$2.AnonymousClass1> exists = LazyKt.lazy(new Function0<ConditionalOperator$Companion$exists$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$exists$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$exists$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m74invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$exists$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        if (second == null || !(second instanceof Boolean)) {
                            return false;
                        }
                        if ((first instanceof Iterable) && CollectionsKt.none((Iterable) first)) {
                            return !((Boolean) second).booleanValue();
                        }
                        return Intrinsics.areEqual(Boolean.valueOf(first != null), second);
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') exists";
                    }
                };
            }
        });

        /* JADX INFO: renamed from: ne$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$ne$2.AnonymousClass1> ne = LazyKt.lazy(new Function0<ConditionalOperator$Companion$ne$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$ne$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$ne$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m79invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$ne$2.1
                    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        boolean zEquals;
                        if (first != null && second != null) {
                            if ((first instanceof Number) && (second instanceof Double)) {
                                return ConditionalOperatorKt.compareNumbers((Number) first, ((Number) second).doubleValue()) != 0;
                            }
                            if (first instanceof Set) {
                                Iterable iterable = (Iterable) first;
                                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                    return true;
                                }
                                for (Object obj : iterable) {
                                    if ((obj instanceof InteractionResponse.IdResponse) && (second instanceof String)) {
                                        zEquals = StringsKt.equals(((InteractionResponse.IdResponse) obj).getId(), (String) second, true);
                                    } else if ((obj instanceof InteractionResponse.LongResponse) && (second instanceof Double)) {
                                        if (ConditionalOperatorKt.compareNumbers(Long.valueOf(((InteractionResponse.LongResponse) obj).getResponse()), ((Number) second).doubleValue()) == 0) {
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } else if ((obj instanceof InteractionResponse.StringResponse) && (second instanceof String)) {
                                        zEquals = StringsKt.equals(((InteractionResponse.StringResponse) obj).getResponse(), (String) second, true);
                                    } else {
                                        if ((obj instanceof InteractionResponse.OtherResponse) && (second instanceof String)) {
                                            InteractionResponse.OtherResponse otherResponse = (InteractionResponse.OtherResponse) obj;
                                            String str = (String) second;
                                            if (StringsKt.equals(otherResponse.getId(), str, true) || StringsKt.equals(otherResponse.getResponse(), str, true)) {
                                                zEquals = true;
                                            }
                                        }
                                        zEquals = false;
                                    }
                                    if (zEquals) {
                                        return false;
                                    }
                                }
                                return true;
                            }
                            if (!Intrinsics.areEqual(first.getClass(), second.getClass())) {
                                return false;
                            }
                            if ((first instanceof String) && (second instanceof String)) {
                                return !StringsKt.equals((String) first, (String) second, true);
                            }
                            if (ConditionalOperatorKt.compare(first, second) != 0) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') not equal to '" + second + '\'';
                    }
                };
            }
        });

        /* JADX INFO: renamed from: eq$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$eq$2.AnonymousClass1> eq = LazyKt.lazy(new Function0<ConditionalOperator$Companion$eq$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$eq$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$eq$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m73invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$eq$2.1
                    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        boolean zEquals;
                        if (first == null && second == null) {
                            return true;
                        }
                        if (first != null && second != null) {
                            if ((first instanceof Number) && (second instanceof Double)) {
                                return ConditionalOperatorKt.compareNumbers((Number) first, ((Number) second).doubleValue()) == 0;
                            }
                            if (first instanceof Set) {
                                Iterable iterable = (Iterable) first;
                                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                    return false;
                                }
                                for (Object obj : iterable) {
                                    if ((obj instanceof InteractionResponse.IdResponse) && (second instanceof String)) {
                                        zEquals = StringsKt.equals(((InteractionResponse.IdResponse) obj).getId(), (String) second, true);
                                    } else if ((obj instanceof InteractionResponse.LongResponse) && (second instanceof Double)) {
                                        if (ConditionalOperatorKt.compareNumbers(Long.valueOf(((InteractionResponse.LongResponse) obj).getResponse()), ((Number) second).doubleValue()) == 0) {
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } else if ((obj instanceof InteractionResponse.StringResponse) && (second instanceof String)) {
                                        zEquals = StringsKt.equals(((InteractionResponse.StringResponse) obj).getResponse(), (String) second, true);
                                    } else {
                                        if ((obj instanceof InteractionResponse.OtherResponse) && (second instanceof String)) {
                                            InteractionResponse.OtherResponse otherResponse = (InteractionResponse.OtherResponse) obj;
                                            String str = (String) second;
                                            if (StringsKt.equals(otherResponse.getId(), str, true) || StringsKt.equals(otherResponse.getResponse(), str, true)) {
                                                zEquals = true;
                                            }
                                        }
                                        zEquals = false;
                                    }
                                    if (zEquals) {
                                        return true;
                                    }
                                }
                                return false;
                            }
                            if (!Intrinsics.areEqual(first.getClass(), second.getClass())) {
                                return false;
                            }
                            if ((first instanceof String) && (second instanceof String)) {
                                return StringsKt.equals((String) first, (String) second, true);
                            }
                            if (ConditionalOperatorKt.compare(first, second) == 0) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') equal to '" + second + '\'';
                    }
                };
            }
        });

        /* JADX INFO: renamed from: lt$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$lt$2.AnonymousClass1> lt = LazyKt.lazy(new Function0<ConditionalOperator$Companion$lt$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$lt$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$lt$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m77invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$lt$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        if (first != null && second != null) {
                            if ((first instanceof Number) && (second instanceof Double)) {
                                return ConditionalOperatorKt.compareNumbers((Number) first, ((Number) second).doubleValue()) < 0;
                            }
                            if ((first instanceof Set) && (second instanceof Double)) {
                                Iterable iterable = (Iterable) first;
                                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                    return false;
                                }
                                for (Object obj : iterable) {
                                    if ((obj instanceof InteractionResponse.LongResponse) && ConditionalOperatorKt.compareNumbers(Long.valueOf(((InteractionResponse.LongResponse) obj).getResponse()), ((Number) second).doubleValue()) < 0) {
                                        return true;
                                    }
                                }
                                return false;
                            }
                            if (Intrinsics.areEqual(first.getClass(), second.getClass()) && ConditionalOperatorKt.compare(first, second) < 0) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') less than '" + second + '\'';
                    }
                };
            }
        });

        /* JADX INFO: renamed from: lte$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$lte$2.AnonymousClass1> lte = LazyKt.lazy(new Function0<ConditionalOperator$Companion$lte$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$lte$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$lte$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m78invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$lte$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        if (first != null && second != null) {
                            if ((first instanceof Number) && (second instanceof Double)) {
                                return ConditionalOperatorKt.compareNumbers((Number) first, ((Number) second).doubleValue()) <= 0;
                            }
                            if ((first instanceof Set) && (second instanceof Double)) {
                                Iterable iterable = (Iterable) first;
                                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                    return false;
                                }
                                for (Object obj : iterable) {
                                    if ((obj instanceof InteractionResponse.LongResponse) && ConditionalOperatorKt.compareNumbers(Long.valueOf(((InteractionResponse.LongResponse) obj).getResponse()), ((Number) second).doubleValue()) <= 0) {
                                        return true;
                                    }
                                }
                                return false;
                            }
                            if (Intrinsics.areEqual(first.getClass(), second.getClass()) && ConditionalOperatorKt.compare(first, second) <= 0) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') is less than or equal to '" + second + '\'';
                    }
                };
            }
        });

        /* JADX INFO: renamed from: gt$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$gt$2.AnonymousClass1> gt = LazyKt.lazy(new Function0<ConditionalOperator$Companion$gt$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$gt$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$gt$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m75invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$gt$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        if (first != null && second != null) {
                            if ((first instanceof Number) && (second instanceof Double)) {
                                return ConditionalOperatorKt.compareNumbers((Number) first, ((Number) second).doubleValue()) > 0;
                            }
                            if ((first instanceof Set) && (second instanceof Double)) {
                                Iterable iterable = (Iterable) first;
                                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                    return false;
                                }
                                for (Object obj : iterable) {
                                    if ((obj instanceof InteractionResponse.LongResponse) && ConditionalOperatorKt.compareNumbers(Long.valueOf(((InteractionResponse.LongResponse) obj).getResponse()), ((Number) second).doubleValue()) > 0) {
                                        return true;
                                    }
                                }
                                return false;
                            }
                            if (Intrinsics.areEqual(first.getClass(), second.getClass()) && ConditionalOperatorKt.compare(first, second) > 0) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') greater than '" + second + '\'';
                    }
                };
            }
        });

        /* JADX INFO: renamed from: gte$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$gte$2.AnonymousClass1> gte = LazyKt.lazy(new Function0<ConditionalOperator$Companion$gte$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$gte$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$gte$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m76invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$gte$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        if (first != null && second != null) {
                            if ((first instanceof Number) && (second instanceof Double)) {
                                return ConditionalOperatorKt.compareNumbers((Number) first, ((Number) second).doubleValue()) >= 0;
                            }
                            if ((first instanceof Set) && (second instanceof Double)) {
                                Iterable iterable = (Iterable) first;
                                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                    return false;
                                }
                                for (Object obj : iterable) {
                                    if ((obj instanceof InteractionResponse.LongResponse) && ConditionalOperatorKt.compareNumbers(Long.valueOf(((InteractionResponse.LongResponse) obj).getResponse()), ((Number) second).doubleValue()) >= 0) {
                                        return true;
                                    }
                                }
                                return false;
                            }
                            if (Intrinsics.areEqual(first.getClass(), second.getClass()) && ConditionalOperatorKt.compare(first, second) >= 0) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') is greater than or equal to '" + second + '\'';
                    }
                };
            }
        });

        /* JADX INFO: renamed from: contains$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$contains$2.AnonymousClass1> contains = LazyKt.lazy(new Function0<ConditionalOperator$Companion$contains$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$contains$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$contains$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m71invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$contains$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        String response;
                        if (first == null || second == null) {
                            return false;
                        }
                        if (!(first instanceof Set) || !(second instanceof String)) {
                            if ((first instanceof String) && (second instanceof String)) {
                                return StringsKt.contains((CharSequence) first, (CharSequence) second, true);
                            }
                            return false;
                        }
                        Iterable iterable = (Iterable) first;
                        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                            return false;
                        }
                        for (Object obj : iterable) {
                            if (obj instanceof InteractionResponse.StringResponse ? StringsKt.contains(((InteractionResponse.StringResponse) obj).getResponse(), (CharSequence) second, true) : (obj instanceof InteractionResponse.OtherResponse) && (response = ((InteractionResponse.OtherResponse) obj).getResponse()) != null && StringsKt.contains(response, (CharSequence) second, true)) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') contains '" + second + '\'';
                    }
                };
            }
        });

        /* JADX INFO: renamed from: starts_with$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$starts_with$2.AnonymousClass1> starts_with = LazyKt.lazy(new Function0<ConditionalOperator$Companion$starts_with$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$starts_with$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$starts_with$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m80invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$starts_with$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        String response;
                        if (!(first instanceof Set) || !(second instanceof String)) {
                            if ((first instanceof String) && (second instanceof String)) {
                                return StringsKt.startsWith((String) first, (String) second, true);
                            }
                            return false;
                        }
                        Iterable iterable = (Iterable) first;
                        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                            return false;
                        }
                        for (Object obj : iterable) {
                            if (obj instanceof InteractionResponse.StringResponse ? StringsKt.startsWith(((InteractionResponse.StringResponse) obj).getResponse(), (String) second, true) : (obj instanceof InteractionResponse.OtherResponse) && (response = ((InteractionResponse.OtherResponse) obj).getResponse()) != null && StringsKt.startsWith(response, (String) second, true)) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') starts with '" + second + '\'';
                    }
                };
            }
        });

        /* JADX INFO: renamed from: ends_with$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$ends_with$2.AnonymousClass1> ends_with = LazyKt.lazy(new Function0<ConditionalOperator$Companion$ends_with$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$ends_with$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$ends_with$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m72invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$ends_with$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        String response;
                        if (!(first instanceof Set) || !(second instanceof String)) {
                            if ((first instanceof String) && (second instanceof String)) {
                                return StringsKt.endsWith((String) first, (String) second, true);
                            }
                            return false;
                        }
                        Iterable iterable = (Iterable) first;
                        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                            return false;
                        }
                        for (Object obj : iterable) {
                            if (obj instanceof InteractionResponse.StringResponse ? StringsKt.endsWith(((InteractionResponse.StringResponse) obj).getResponse(), (String) second, true) : (obj instanceof InteractionResponse.OtherResponse) && (response = ((InteractionResponse.OtherResponse) obj).getResponse()) != null && StringsKt.endsWith(response, (String) second, true)) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return description + " ('" + first + "') ends with '" + second + '\'';
                    }
                };
            }
        });

        /* JADX INFO: renamed from: before$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$before$2.AnonymousClass1> before = LazyKt.lazy(new Function0<ConditionalOperator$Companion$before$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$before$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$before$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m70invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$before$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        return (first instanceof DateTime) && (second instanceof DateTime) && ((DateTime) first).compareTo((DateTime) second) < 0;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(description);
                        sb2.append(" ('");
                        ConditionalOperator.Companion companion = ConditionalOperator.Companion.$$INSTANCE;
                        sb2.append(companion.toPrettyDate(first));
                        sb2.append("') before date '");
                        sb2.append(companion.toPrettyDate(second));
                        sb2.append('\'');
                        return sb2.toString();
                    }
                };
            }
        });

        /* JADX INFO: renamed from: after$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$after$2.AnonymousClass1> after = LazyKt.lazy(new Function0<ConditionalOperator$Companion$after$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$after$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$after$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m69invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$after$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        return (first instanceof DateTime) && (second instanceof DateTime) && ((DateTime) first).compareTo((DateTime) second) > 0;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(description);
                        sb2.append(" ('");
                        ConditionalOperator.Companion companion = ConditionalOperator.Companion.$$INSTANCE;
                        sb2.append(companion.toPrettyDate(first));
                        sb2.append("') after date '");
                        sb2.append(companion.toPrettyDate(second));
                        sb2.append('\'');
                        return sb2.toString();
                    }
                };
            }
        });

        /* JADX INFO: renamed from: unknown$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<ConditionalOperator$Companion$unknown$2.AnonymousClass1> unknown = LazyKt.lazy(new Function0<ConditionalOperator$Companion$unknown$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$unknown$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$unknown$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m81invoke() {
                return new ConditionalOperator() { // from class: apptentive.com.android.feedback.engagement.criteria.ConditionalOperator$Companion$unknown$2.1
                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    public boolean apply(@Nullable Object first, @Nullable Object second) {
                        return false;
                    }

                    @Override // apptentive.com.android.feedback.engagement.criteria.ConditionalOperator
                    @NotNull
                    public String description(@NotNull String description, @Nullable Object first, @Nullable Object second) {
                        Intrinsics.checkNotNullParameter(description, "description");
                        return "Unknown field '" + description + '\'';
                    }
                };
            }
        });

        private Companion() {
        }

        private final ConditionalOperator getAfter() {
            return (ConditionalOperator) after.getValue();
        }

        private final ConditionalOperator getBefore() {
            return (ConditionalOperator) before.getValue();
        }

        private final ConditionalOperator getContains() {
            return (ConditionalOperator) contains.getValue();
        }

        private final ConditionalOperator getEnds_with() {
            return (ConditionalOperator) ends_with.getValue();
        }

        private final ConditionalOperator getEq() {
            return (ConditionalOperator) eq.getValue();
        }

        private final ConditionalOperator getExists() {
            return (ConditionalOperator) exists.getValue();
        }

        private final ConditionalOperator getGt() {
            return (ConditionalOperator) gt.getValue();
        }

        private final ConditionalOperator getGte() {
            return (ConditionalOperator) gte.getValue();
        }

        private final ConditionalOperator getLt() {
            return (ConditionalOperator) lt.getValue();
        }

        private final ConditionalOperator getLte() {
            return (ConditionalOperator) lte.getValue();
        }

        private final ConditionalOperator getNe() {
            return (ConditionalOperator) ne.getValue();
        }

        private final ConditionalOperator getStarts_with() {
            return (ConditionalOperator) starts_with.getValue();
        }

        private final ConditionalOperator getUnknown() {
            return (ConditionalOperator) unknown.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String toPrettyDate(Object value) {
            if (!(value instanceof DateTime)) {
                return String.valueOf(value);
            }
            String str = new SimpleDateFormat("yyyy-dd-MM HH:mm:ss:SSS", Locale.US).format(new Date(((long) ((DateTime) value).getSeconds()) * ((long) TextModalViewModel.MAX_IMAGE_WIDTH)));
            Intrinsics.checkNotNullExpressionValue(str, "{\n                val da…() * 1000))\n            }");
            return str;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @NotNull
        public final ConditionalOperator parse$apptentive_feedback_release(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1211297213:
                    if (value.equals("$contains")) {
                        return getContains();
                    }
                    break;
                case -617255600:
                    if (value.equals("$starts_with")) {
                        return getStarts_with();
                    }
                    break;
                case -273425911:
                    if (value.equals("$ends_with")) {
                        return getEnds_with();
                    }
                    break;
                case 37840:
                    if (value.equals("$eq")) {
                        return getEq();
                    }
                    break;
                case 37905:
                    if (value.equals("$gt")) {
                        return getGt();
                    }
                    break;
                case 38060:
                    if (value.equals("$lt")) {
                        return getLt();
                    }
                    break;
                case 38107:
                    if (value.equals("$ne")) {
                        return getNe();
                    }
                    break;
                case 1175156:
                    if (value.equals("$gte")) {
                        return getGte();
                    }
                    break;
                case 1179961:
                    if (value.equals("$lte")) {
                        return getLte();
                    }
                    break;
                case 492475555:
                    if (value.equals("$before")) {
                        return getBefore();
                    }
                    break;
                case 596003200:
                    if (value.equals("$exists")) {
                        return getExists();
                    }
                    break;
                case 1123384376:
                    if (value.equals("$after")) {
                        return getAfter();
                    }
                    break;
            }
            return getUnknown();
        }
    }

    boolean apply(@Nullable Object first, @Nullable Object second);

    @NotNull
    String description(@NotNull String description, @Nullable Object first, @Nullable Object second);
}

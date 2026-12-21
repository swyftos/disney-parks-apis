package org.apache.commons.lang3.function;

import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class Predicates {
    private static final Predicate TRUE = new Predicate() { // from class: org.apache.commons.lang3.function.Predicates$$ExternalSyntheticLambda0
        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return Predicates.lambda$static$0(obj);
        }
    };
    private static final Predicate FALSE = new Predicate() { // from class: org.apache.commons.lang3.function.Predicates$$ExternalSyntheticLambda1
        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return Predicates.lambda$static$1(obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$0(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$1(Object obj) {
        return false;
    }

    public static <T> Predicate<T> falsePredicate() {
        return FALSE;
    }

    public static <T> Predicate<T> truePredicate() {
        return TRUE;
    }
}

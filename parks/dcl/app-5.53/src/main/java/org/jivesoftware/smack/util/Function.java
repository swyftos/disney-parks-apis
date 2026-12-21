package org.jivesoftware.smack.util;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface Function<R, T> {
    static /* synthetic */ Object $r8$lambda$T2wYwZLzDp5wO40rbn3Cifw5dsY(Object obj) {
        return obj;
    }

    R apply(T t);

    static <T> Function<T, T> identity() {
        return new Function() { // from class: org.jivesoftware.smack.util.Function$$ExternalSyntheticLambda0
            @Override // org.jivesoftware.smack.util.Function
            public final Object apply(Object obj) {
                return Function.$r8$lambda$T2wYwZLzDp5wO40rbn3Cifw5dsY(obj);
            }
        };
    }
}

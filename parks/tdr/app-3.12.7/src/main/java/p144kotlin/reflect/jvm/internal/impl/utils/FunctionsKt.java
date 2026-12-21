package p144kotlin.reflect.jvm.internal.impl.utils;

import Ka.l;
import Ka.p;
import Ka.q;
import p337za.G;

/* JADX INFO: compiled from: functions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class FunctionsKt {
    private static final l<Object, Object> IDENTITY = new l() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$3
        @Override // Ka.l
        public Object invoke(Object obj) {
            return FunctionsKt.IDENTITY$lambda$0(obj);
        }
    };
    private static final l<Object, Boolean> ALWAYS_TRUE = new l() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$4
        @Override // Ka.l
        public Object invoke(Object obj) {
            return Boolean.valueOf(FunctionsKt.ALWAYS_TRUE$lambda$1(obj));
        }
    };
    private static final l<Object, Object> ALWAYS_NULL = new l() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$ALWAYS_NULL$1
        @Override // Ka.l
        public final Void invoke(Object obj) {
            return null;
        }
    };
    private static final l<Object, G> DO_NOTHING = new l() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$5
        @Override // Ka.l
        public Object invoke(Object obj) {
            return FunctionsKt.DO_NOTHING$lambda$2(obj);
        }
    };
    private static final p<Object, Object, G> DO_NOTHING_2 = new p() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$6
        @Override // Ka.p
        public Object invoke(Object obj, Object obj2) {
            return FunctionsKt.DO_NOTHING_2$lambda$3(obj, obj2);
        }
    };
    private static final q<Object, Object, Object, G> DO_NOTHING_3 = new q() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$7
        @Override // Ka.q
        public Object invoke(Object obj, Object obj2, Object obj3) {
            return FunctionsKt.DO_NOTHING_3$lambda$4(obj, obj2, obj3);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ALWAYS_TRUE$lambda$1(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G DO_NOTHING$lambda$2(Object obj) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G DO_NOTHING_2$lambda$3(Object obj, Object obj2) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G DO_NOTHING_3$lambda$4(Object obj, Object obj2, Object obj3) {
        return G.f62060a;
    }

    public static final <T> l<T, Boolean> alwaysTrue() {
        return (l<T, Boolean>) ALWAYS_TRUE;
    }

    public static final q<Object, Object, Object, G> getDO_NOTHING_3() {
        return DO_NOTHING_3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object IDENTITY$lambda$0(Object obj) {
        return obj;
    }
}

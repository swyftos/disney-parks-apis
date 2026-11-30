package com.contentsquare.android.internal.core.logmonitor.processing;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Serializable
public enum a {
    WARN,
    ERROR,
    CRITICAL;

    public static final b Companion = new b();
    public static final Lazy<KSerializer<Object>> a = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<KSerializer<Object>>() { // from class: com.contentsquare.android.internal.core.logmonitor.processing.a.a
        public final Object invoke() {
            return EnumsKt.createAnnotatedEnumSerializer("com.contentsquare.android.internal.core.logmonitor.processing.LogLevel", a.values(), new String[]{"warn", "error", "critical"}, new Annotation[][]{null, null, null}, (Annotation[]) null);
        }
    });

    public static final class b {
        public final KSerializer<a> serializer() {
            return (KSerializer) a.a.getValue();
        }
    }
}

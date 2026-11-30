package com.disney.wdpro.facilityui.util;

import com.google.common.collect.w0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\u0016\u0010\t\u001a\u0012\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00000\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJK\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\r2\u0016\u0010\t\u001a\u0012\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/util/b0;", "", "<init>", "()V", "K", "V", "", "values", "Lcom/google/common/base/k;", "keyFunction", "Lcom/google/common/collect/w0;", "b", "(Ljava/util/Iterator;Lcom/google/common/base/k;)Lcom/google/common/collect/w0;", "", "a", "(Ljava/lang/Iterable;Lcom/google/common/base/k;)Lcom/google/common/collect/w0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 {

    @NotNull
    public static final b0 INSTANCE = new b0();

    private b0() {
    }

    private final <K, V> w0<K, V> b(Iterator<? extends V> values, com.google.common.base.k<? super V, K> keyFunction) {
        w0.a aVarE = w0.E();
        while (values.hasNext()) {
            V next = values.next();
            Object objApply = keyFunction.apply(next);
            if (objApply != null && next != null) {
                aVarE.f(objApply, next);
            }
        }
        w0<K, V> w0VarE = aVarE.e();
        Intrinsics.checkNotNullExpressionValue(w0VarE, "build(...)");
        return w0VarE;
    }

    @NotNull
    public final <K, V> w0<K, V> a(@NotNull Iterable<? extends V> values, @NotNull com.google.common.base.k<? super V, K> keyFunction) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(keyFunction, "keyFunction");
        return b(values.iterator(), keyFunction);
    }
}

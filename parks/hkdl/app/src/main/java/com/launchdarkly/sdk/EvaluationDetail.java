package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(EvaluationDetailTypeAdapterFactory.class)
public final class EvaluationDetail<T> implements com.launchdarkly.sdk.json.c {
    private static final Iterable<EvaluationDetail<?>> BOOLEAN_SINGLETONS = a();
    public static final int NO_VARIATION = -1;
    private final EvaluationReason reason;
    private final T value;
    private final int variationIndex;

    private EvaluationDetail(T t, int i, EvaluationReason evaluationReason) {
        this.value = t;
        this.variationIndex = i < 0 ? -1 : i;
        this.reason = evaluationReason;
    }

    private static Iterable<EvaluationDetail<?>> a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            int i2 = 0;
            while (i2 < 2) {
                int i3 = 0;
                while (i3 < 2) {
                    for (int i4 = 0; i4 < 2; i4++) {
                        Object objU = i4 == 0 ? LDValue.u(i3 == 1) : Boolean.valueOf(i3 == 1);
                        int i5 = i3 == 0 ? i : 1 - i;
                        arrayList.add(new EvaluationDetail(objU, i5, i5 == i2 ? EvaluationReason.k() : EvaluationReason.b()));
                    }
                    i3++;
                }
                i2++;
            }
        }
        return arrayList;
    }

    public static <T> EvaluationDetail<T> b(T t, int i, EvaluationReason evaluationReason) {
        if (t != null && (t.getClass() == Boolean.class || t.getClass() == LDValueBool.class)) {
            Iterator<EvaluationDetail<?>> it = BOOLEAN_SINGLETONS.iterator();
            while (it.hasNext()) {
                EvaluationDetail<T> evaluationDetail = (EvaluationDetail) it.next();
                if (((EvaluationDetail) evaluationDetail).value == t && ((EvaluationDetail) evaluationDetail).variationIndex == i && ((EvaluationDetail) evaluationDetail).reason == evaluationReason) {
                    return evaluationDetail;
                }
            }
        }
        return new EvaluationDetail<>(t, i, evaluationReason);
    }

    public EvaluationReason c() {
        return this.reason;
    }

    public T d() {
        return this.value;
    }

    public int e() {
        return this.variationIndex;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EvaluationDetail) {
            EvaluationDetail evaluationDetail = (EvaluationDetail) obj;
            if (Objects.equals(this.reason, evaluationDetail.reason) && this.variationIndex == evaluationDetail.variationIndex && Objects.equals(this.value, evaluationDetail.value)) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.variationIndex < 0;
    }

    public int hashCode() {
        return Objects.hash(this.reason, Integer.valueOf(this.variationIndex), this.value);
    }

    public String toString() {
        return "{" + this.value + "," + this.variationIndex + "," + this.reason + "}";
    }
}

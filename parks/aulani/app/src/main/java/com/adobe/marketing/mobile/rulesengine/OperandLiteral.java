package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OperandLiteral<T> implements Operand<T> {
    private final T value;

    public OperandLiteral(T t) {
        this.value = t;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Operand
    public T resolve(Context context) {
        return this.value;
    }
}

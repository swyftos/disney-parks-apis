package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class OperandFunction<T> implements Operand<T> {
    private final FunctionBlock<T> block;
    private final Object[] functionParameters;

    public OperandFunction(FunctionBlock<T> functionBlock, Object... objArr) {
        this.block = functionBlock;
        this.functionParameters = objArr;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Operand
    public T resolve(Context context) {
        return this.block.execute(this.functionParameters);
    }
}

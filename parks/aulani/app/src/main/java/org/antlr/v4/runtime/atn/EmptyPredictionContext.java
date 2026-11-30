package org.antlr.v4.runtime.atn;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class EmptyPredictionContext extends SingletonPredictionContext {
    @Override // org.antlr.v4.runtime.atn.SingletonPredictionContext, org.antlr.v4.runtime.atn.PredictionContext
    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override // org.antlr.v4.runtime.atn.SingletonPredictionContext, org.antlr.v4.runtime.atn.PredictionContext
    public PredictionContext getParent(int i) {
        return null;
    }

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public boolean isEmpty() {
        return true;
    }

    @Override // org.antlr.v4.runtime.atn.SingletonPredictionContext, org.antlr.v4.runtime.atn.PredictionContext
    public int size() {
        return 1;
    }

    public EmptyPredictionContext() {
        super(null, Integer.MAX_VALUE);
    }

    @Override // org.antlr.v4.runtime.atn.SingletonPredictionContext, org.antlr.v4.runtime.atn.PredictionContext
    public int getReturnState(int i) {
        return this.returnState;
    }

    @Override // org.antlr.v4.runtime.atn.SingletonPredictionContext
    public String toString() {
        return "$";
    }
}

package org.antlr.v4.runtime.atn;

import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class SingletonPredictionContext extends PredictionContext {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public final PredictionContext parent;
    public final int returnState;

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public int size() {
        return 1;
    }

    SingletonPredictionContext(PredictionContext predictionContext, int i) {
        super(predictionContext != null ? calculateHashCode(predictionContext, i) : calculateEmptyHashCode());
        this.parent = predictionContext;
        this.returnState = i;
    }

    public static SingletonPredictionContext create(PredictionContext predictionContext, int i) {
        if (i == Integer.MAX_VALUE && predictionContext == null) {
            return EMPTY;
        }
        return new SingletonPredictionContext(predictionContext, i);
    }

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public PredictionContext getParent(int i) {
        return this.parent;
    }

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public int getReturnState(int i) {
        return this.returnState;
    }

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public boolean equals(Object obj) {
        PredictionContext predictionContext;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingletonPredictionContext) || hashCode() != obj.hashCode()) {
            return false;
        }
        SingletonPredictionContext singletonPredictionContext = (SingletonPredictionContext) obj;
        return this.returnState == singletonPredictionContext.returnState && (predictionContext = this.parent) != null && predictionContext.equals(singletonPredictionContext.parent);
    }

    public String toString() {
        PredictionContext predictionContext = this.parent;
        String string = predictionContext != null ? predictionContext.toString() : "";
        if (string.length() == 0) {
            int i = this.returnState;
            if (i == Integer.MAX_VALUE) {
                return "$";
            }
            return String.valueOf(i);
        }
        return String.valueOf(this.returnState) + StringUtils.SPACE + string;
    }
}

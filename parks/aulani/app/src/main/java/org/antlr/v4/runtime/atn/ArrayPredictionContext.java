package org.antlr.v4.runtime.atn;

import java.util.Arrays;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ArrayPredictionContext extends PredictionContext {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public final PredictionContext[] parents;
    public final int[] returnStates;

    public ArrayPredictionContext(SingletonPredictionContext singletonPredictionContext) {
        this(new PredictionContext[]{singletonPredictionContext.parent}, new int[]{singletonPredictionContext.returnState});
    }

    public ArrayPredictionContext(PredictionContext[] predictionContextArr, int[] iArr) {
        super(calculateHashCode(predictionContextArr, iArr));
        this.parents = predictionContextArr;
        this.returnStates = iArr;
    }

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public boolean isEmpty() {
        return this.returnStates[0] == Integer.MAX_VALUE;
    }

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public int size() {
        return this.returnStates.length;
    }

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public PredictionContext getParent(int i) {
        return this.parents[i];
    }

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public int getReturnState(int i) {
        return this.returnStates[i];
    }

    @Override // org.antlr.v4.runtime.atn.PredictionContext
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArrayPredictionContext) || hashCode() != obj.hashCode()) {
            return false;
        }
        ArrayPredictionContext arrayPredictionContext = (ArrayPredictionContext) obj;
        return Arrays.equals(this.returnStates, arrayPredictionContext.returnStates) && Arrays.equals(this.parents, arrayPredictionContext.parents);
    }

    public String toString() {
        if (isEmpty()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < this.returnStates.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = this.returnStates[i];
            if (i2 == Integer.MAX_VALUE) {
                sb.append("$");
            } else {
                sb.append(i2);
                if (this.parents[i] != null) {
                    sb.append(' ');
                    sb.append(this.parents[i].toString());
                } else {
                    sb.append("null");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

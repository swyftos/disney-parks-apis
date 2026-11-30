package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.misc.MurmurHash;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ATNConfig {
    public final int alt;
    public PredictionContext context;
    public int reachesIntoOuterContext;
    public final SemanticContext semanticContext;
    public final ATNState state;

    public ATNConfig(ATNConfig aTNConfig) {
        this.state = aTNConfig.state;
        this.alt = aTNConfig.alt;
        this.context = aTNConfig.context;
        this.semanticContext = aTNConfig.semanticContext;
        this.reachesIntoOuterContext = aTNConfig.reachesIntoOuterContext;
    }

    public ATNConfig(ATNState aTNState, int i, PredictionContext predictionContext) {
        this(aTNState, i, predictionContext, SemanticContext.NONE);
    }

    public ATNConfig(ATNState aTNState, int i, PredictionContext predictionContext, SemanticContext semanticContext) {
        this.state = aTNState;
        this.alt = i;
        this.context = predictionContext;
        this.semanticContext = semanticContext;
    }

    public ATNConfig(ATNConfig aTNConfig, ATNState aTNState) {
        this(aTNConfig, aTNState, aTNConfig.context, aTNConfig.semanticContext);
    }

    public ATNConfig(ATNConfig aTNConfig, ATNState aTNState, SemanticContext semanticContext) {
        this(aTNConfig, aTNState, aTNConfig.context, semanticContext);
    }

    public ATNConfig(ATNConfig aTNConfig, SemanticContext semanticContext) {
        this(aTNConfig, aTNConfig.state, aTNConfig.context, semanticContext);
    }

    public ATNConfig(ATNConfig aTNConfig, ATNState aTNState, PredictionContext predictionContext) {
        this(aTNConfig, aTNState, predictionContext, aTNConfig.semanticContext);
    }

    public ATNConfig(ATNConfig aTNConfig, ATNState aTNState, PredictionContext predictionContext, SemanticContext semanticContext) {
        this.state = aTNState;
        this.alt = aTNConfig.alt;
        this.context = predictionContext;
        this.semanticContext = semanticContext;
        this.reachesIntoOuterContext = aTNConfig.reachesIntoOuterContext;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ATNConfig) {
            return equals((ATNConfig) obj);
        }
        return false;
    }

    public boolean equals(ATNConfig aTNConfig) {
        PredictionContext predictionContext;
        PredictionContext predictionContext2;
        if (this == aTNConfig) {
            return true;
        }
        return aTNConfig != null && this.state.stateNumber == aTNConfig.state.stateNumber && this.alt == aTNConfig.alt && ((predictionContext = this.context) == (predictionContext2 = aTNConfig.context) || (predictionContext != null && predictionContext.equals(predictionContext2))) && this.semanticContext.equals(aTNConfig.semanticContext);
    }

    public int hashCode() {
        return MurmurHash.finish(MurmurHash.update(MurmurHash.update(MurmurHash.update(MurmurHash.update(MurmurHash.initialize(7), this.state.stateNumber), this.alt), this.context), this.semanticContext), 4);
    }

    public String toString() {
        return toString(null, true);
    }

    public String toString(Recognizer<?, ?> recognizer, boolean z) {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.state);
        if (z) {
            sb.append(",");
            sb.append(this.alt);
        }
        if (this.context != null) {
            sb.append(",[");
            sb.append(this.context.toString());
            sb.append("]");
        }
        SemanticContext semanticContext = this.semanticContext;
        if (semanticContext != null && semanticContext != SemanticContext.NONE) {
            sb.append(",");
            sb.append(this.semanticContext);
        }
        if (this.reachesIntoOuterContext > 0) {
            sb.append(",up=").append(this.reachesIntoOuterContext);
        }
        sb.append(')');
        return sb.toString();
    }
}

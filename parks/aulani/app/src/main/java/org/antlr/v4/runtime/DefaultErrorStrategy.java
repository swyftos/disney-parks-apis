package org.antlr.v4.runtime;

import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNState;
import org.antlr.v4.runtime.atn.RuleTransition;
import org.antlr.v4.runtime.misc.IntSet;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.misc.Pair;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class DefaultErrorStrategy implements ANTLRErrorStrategy {
    protected boolean errorRecoveryMode = false;
    protected int lastErrorIndex = -1;
    protected IntervalSet lastErrorStates;

    @Override // org.antlr.v4.runtime.ANTLRErrorStrategy
    public void reset(Parser parser) {
        endErrorCondition(parser);
    }

    protected void beginErrorCondition(Parser parser) {
        this.errorRecoveryMode = true;
    }

    @Override // org.antlr.v4.runtime.ANTLRErrorStrategy
    public boolean inErrorRecoveryMode(Parser parser) {
        return this.errorRecoveryMode;
    }

    protected void endErrorCondition(Parser parser) {
        this.errorRecoveryMode = false;
        this.lastErrorStates = null;
        this.lastErrorIndex = -1;
    }

    @Override // org.antlr.v4.runtime.ANTLRErrorStrategy
    public void reportMatch(Parser parser) {
        endErrorCondition(parser);
    }

    @Override // org.antlr.v4.runtime.ANTLRErrorStrategy
    public void reportError(Parser parser, RecognitionException recognitionException) {
        if (inErrorRecoveryMode(parser)) {
            return;
        }
        beginErrorCondition(parser);
        if (recognitionException instanceof NoViableAltException) {
            reportNoViableAlternative(parser, (NoViableAltException) recognitionException);
            return;
        }
        if (recognitionException instanceof InputMismatchException) {
            reportInputMismatch(parser, (InputMismatchException) recognitionException);
        } else if (recognitionException instanceof FailedPredicateException) {
            reportFailedPredicate(parser, (FailedPredicateException) recognitionException);
        } else {
            System.err.println("unknown recognition error type: " + recognitionException.getClass().getName());
            parser.notifyErrorListeners(recognitionException.getOffendingToken(), recognitionException.getMessage(), recognitionException);
        }
    }

    @Override // org.antlr.v4.runtime.ANTLRErrorStrategy
    public void recover(Parser parser, RecognitionException recognitionException) {
        IntervalSet intervalSet;
        if (this.lastErrorIndex == parser.getInputStream().index() && (intervalSet = this.lastErrorStates) != null && intervalSet.contains(parser.getState())) {
            parser.consume();
        }
        this.lastErrorIndex = parser.getInputStream().index();
        if (this.lastErrorStates == null) {
            this.lastErrorStates = new IntervalSet(new int[0]);
        }
        this.lastErrorStates.add(parser.getState());
        consumeUntil(parser, getErrorRecoverySet(parser));
    }

    @Override // org.antlr.v4.runtime.ANTLRErrorStrategy
    public void sync(Parser parser) throws RecognitionException {
        ATNState aTNState = parser.getInterpreter().atn.states.get(parser.getState());
        if (inErrorRecoveryMode(parser)) {
            return;
        }
        int iLA = parser.getInputStream().LA(1);
        if (parser.getATN().nextTokens(aTNState).contains(iLA) || iLA == -1 || parser.isExpectedToken(iLA)) {
            return;
        }
        int stateType = aTNState.getStateType();
        if (stateType != 3 && stateType != 4 && stateType != 5) {
            switch (stateType) {
                case 9:
                case 11:
                    reportUnwantedToken(parser);
                    consumeUntil(parser, parser.getExpectedTokens().or((IntSet) getErrorRecoverySet(parser)));
                    return;
                case 10:
                    break;
                default:
                    return;
            }
        }
        if (singleTokenDeletion(parser) == null) {
            throw new InputMismatchException(parser);
        }
    }

    protected void reportNoViableAlternative(Parser parser, NoViableAltException noViableAltException) {
        String text;
        TokenStream inputStream = parser.getInputStream();
        if (inputStream != null) {
            text = noViableAltException.getStartToken().getType() == -1 ? "<EOF>" : inputStream.getText(noViableAltException.getStartToken(), noViableAltException.getOffendingToken());
        } else {
            text = "<unknown input>";
        }
        parser.notifyErrorListeners(noViableAltException.getOffendingToken(), "no viable alternative at input " + escapeWSAndQuote(text), noViableAltException);
    }

    protected void reportInputMismatch(Parser parser, InputMismatchException inputMismatchException) {
        parser.notifyErrorListeners(inputMismatchException.getOffendingToken(), "mismatched input " + getTokenErrorDisplay(inputMismatchException.getOffendingToken()) + " expecting " + inputMismatchException.getExpectedTokens().toString(parser.getTokenNames()), inputMismatchException);
    }

    protected void reportFailedPredicate(Parser parser, FailedPredicateException failedPredicateException) {
        parser.notifyErrorListeners(failedPredicateException.getOffendingToken(), "rule " + parser.getRuleNames()[parser._ctx.getRuleIndex()] + StringUtils.SPACE + failedPredicateException.getMessage(), failedPredicateException);
    }

    protected void reportUnwantedToken(Parser parser) {
        if (inErrorRecoveryMode(parser)) {
            return;
        }
        beginErrorCondition(parser);
        Token currentToken = parser.getCurrentToken();
        parser.notifyErrorListeners(currentToken, "extraneous input " + getTokenErrorDisplay(currentToken) + " expecting " + getExpectedTokens(parser).toString(parser.getTokenNames()), null);
    }

    protected void reportMissingToken(Parser parser) {
        if (inErrorRecoveryMode(parser)) {
            return;
        }
        beginErrorCondition(parser);
        Token currentToken = parser.getCurrentToken();
        parser.notifyErrorListeners(currentToken, "missing " + getExpectedTokens(parser).toString(parser.getTokenNames()) + " at " + getTokenErrorDisplay(currentToken), null);
    }

    @Override // org.antlr.v4.runtime.ANTLRErrorStrategy
    public Token recoverInline(Parser parser) throws RecognitionException {
        Token tokenSingleTokenDeletion = singleTokenDeletion(parser);
        if (tokenSingleTokenDeletion != null) {
            parser.consume();
            return tokenSingleTokenDeletion;
        }
        if (singleTokenInsertion(parser)) {
            return getMissingSymbol(parser);
        }
        throw new InputMismatchException(parser);
    }

    protected boolean singleTokenInsertion(Parser parser) {
        if (!parser.getInterpreter().atn.nextTokens(parser.getInterpreter().atn.states.get(parser.getState()).transition(0).target, parser._ctx).contains(parser.getInputStream().LA(1))) {
            return false;
        }
        reportMissingToken(parser);
        return true;
    }

    protected Token singleTokenDeletion(Parser parser) {
        if (!getExpectedTokens(parser).contains(parser.getInputStream().LA(2))) {
            return null;
        }
        reportUnwantedToken(parser);
        parser.consume();
        Token currentToken = parser.getCurrentToken();
        reportMatch(parser);
        return currentToken;
    }

    protected Token getMissingSymbol(Parser parser) {
        String str;
        Token currentToken = parser.getCurrentToken();
        int minElement = getExpectedTokens(parser).getMinElement();
        if (minElement == -1) {
            str = "<missing EOF>";
        } else {
            str = "<missing " + parser.getTokenNames()[minElement] + ">";
        }
        String str2 = str;
        Token tokenLT = parser.getInputStream().LT(-1);
        if (currentToken.getType() == -1 && tokenLT != null) {
            currentToken = tokenLT;
        }
        return parser.getTokenFactory().create(new Pair<>(currentToken.getTokenSource(), currentToken.getTokenSource().getInputStream()), minElement, str2, 0, -1, -1, currentToken.getLine(), currentToken.getCharPositionInLine());
    }

    protected IntervalSet getExpectedTokens(Parser parser) {
        return parser.getExpectedTokens();
    }

    protected String getTokenErrorDisplay(Token token) {
        if (token == null) {
            return "<no token>";
        }
        String symbolText = getSymbolText(token);
        if (symbolText == null) {
            if (getSymbolType(token) == -1) {
                symbolText = "<EOF>";
            } else {
                symbolText = "<" + getSymbolType(token) + ">";
            }
        }
        return escapeWSAndQuote(symbolText);
    }

    protected String getSymbolText(Token token) {
        return token.getText();
    }

    protected int getSymbolType(Token token) {
        return token.getType();
    }

    protected String escapeWSAndQuote(String str) {
        return "'" + str.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") + "'";
    }

    protected IntervalSet getErrorRecoverySet(Parser parser) {
        ATN atn = parser.getInterpreter().atn;
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        for (RuleContext ruleContext = parser._ctx; ruleContext != null && ruleContext.invokingState >= 0; ruleContext = ruleContext.parent) {
            intervalSet.addAll((IntSet) atn.nextTokens(((RuleTransition) atn.states.get(ruleContext.invokingState).transition(0)).followState));
        }
        intervalSet.remove(-2);
        return intervalSet;
    }

    protected void consumeUntil(Parser parser, IntervalSet intervalSet) {
        int iLA = parser.getInputStream().LA(1);
        while (iLA != -1 && !intervalSet.contains(iLA)) {
            parser.consume();
            iLA = parser.getInputStream().LA(1);
        }
    }
}

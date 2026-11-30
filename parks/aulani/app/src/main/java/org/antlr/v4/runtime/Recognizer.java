package org.antlr.v4.runtime;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNSimulator;
import org.antlr.v4.runtime.misc.Utils;
import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public abstract class Recognizer<Symbol, ATNInterpreter extends ATNSimulator> {
    public static final int EOF = -1;
    protected ATNInterpreter _interp;
    private List<ANTLRErrorListener> _listeners = new CopyOnWriteArrayList<ANTLRErrorListener>() { // from class: org.antlr.v4.runtime.Recognizer.1
        {
            add(ConsoleErrorListener.INSTANCE);
        }
    };
    private int _stateNumber = -1;
    private static final Map<String[], Map<String, Integer>> tokenTypeMapCache = new WeakHashMap();
    private static final Map<String[], Map<String, Integer>> ruleIndexMapCache = new WeakHashMap();

    public void action(RuleContext ruleContext, int i, int i2) {
    }

    public abstract ATN getATN();

    public abstract String getGrammarFileName();

    public abstract IntStream getInputStream();

    public abstract String[] getRuleNames();

    public abstract TokenFactory<?> getTokenFactory();

    public abstract String[] getTokenNames();

    public boolean precpred(RuleContext ruleContext, int i) {
        return true;
    }

    public boolean sempred(RuleContext ruleContext, int i, int i2) {
        return true;
    }

    public abstract void setInputStream(IntStream intStream);

    public abstract void setTokenFactory(TokenFactory<?> tokenFactory);

    public Map<String, Integer> getTokenTypeMap() {
        Map<String, Integer> mapUnmodifiableMap;
        String[] tokenNames = getTokenNames();
        if (tokenNames == null) {
            throw new UnsupportedOperationException("The current recognizer does not provide a list of token names.");
        }
        Map<String[], Map<String, Integer>> map = tokenTypeMapCache;
        synchronized (map) {
            mapUnmodifiableMap = map.get(tokenNames);
            if (mapUnmodifiableMap == null) {
                Map<String, Integer> map2 = Utils.toMap(tokenNames);
                map2.put("EOF", -1);
                mapUnmodifiableMap = Collections.unmodifiableMap(map2);
                map.put(tokenNames, mapUnmodifiableMap);
            }
        }
        return mapUnmodifiableMap;
    }

    public Map<String, Integer> getRuleIndexMap() {
        Map<String, Integer> mapUnmodifiableMap;
        String[] ruleNames = getRuleNames();
        if (ruleNames == null) {
            throw new UnsupportedOperationException("The current recognizer does not provide a list of rule names.");
        }
        Map<String[], Map<String, Integer>> map = ruleIndexMapCache;
        synchronized (map) {
            mapUnmodifiableMap = map.get(ruleNames);
            if (mapUnmodifiableMap == null) {
                mapUnmodifiableMap = Collections.unmodifiableMap(Utils.toMap(ruleNames));
                map.put(ruleNames, mapUnmodifiableMap);
            }
        }
        return mapUnmodifiableMap;
    }

    public int getTokenType(String str) {
        Integer num = getTokenTypeMap().get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public String getSerializedATN() {
        throw new UnsupportedOperationException("there is no serialized ATN");
    }

    public ATNInterpreter getInterpreter() {
        return this._interp;
    }

    public void setInterpreter(ATNInterpreter atninterpreter) {
        this._interp = atninterpreter;
    }

    public String getErrorHeader(RecognitionException recognitionException) {
        return "line " + recognitionException.getOffendingToken().getLine() + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + recognitionException.getOffendingToken().getCharPositionInLine();
    }

    @Deprecated
    public String getTokenErrorDisplay(Token token) {
        if (token == null) {
            return "<no token>";
        }
        String text = token.getText();
        if (text == null) {
            if (token.getType() == -1) {
                text = "<EOF>";
            } else {
                text = "<" + token.getType() + ">";
            }
        }
        return "'" + text.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") + "'";
    }

    public void addErrorListener(ANTLRErrorListener aNTLRErrorListener) {
        if (aNTLRErrorListener == null) {
            throw new NullPointerException("listener cannot be null.");
        }
        this._listeners.add(aNTLRErrorListener);
    }

    public void removeErrorListener(ANTLRErrorListener aNTLRErrorListener) {
        this._listeners.remove(aNTLRErrorListener);
    }

    public void removeErrorListeners() {
        this._listeners.clear();
    }

    public List<? extends ANTLRErrorListener> getErrorListeners() {
        return this._listeners;
    }

    public ANTLRErrorListener getErrorListenerDispatch() {
        return new ProxyErrorListener(getErrorListeners());
    }

    public final int getState() {
        return this._stateNumber;
    }

    public final void setState(int i) {
        this._stateNumber = i;
    }
}

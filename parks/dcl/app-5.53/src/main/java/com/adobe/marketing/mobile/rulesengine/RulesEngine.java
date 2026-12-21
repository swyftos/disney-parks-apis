package com.adobe.marketing.mobile.rulesengine;

import com.adobe.marketing.mobile.rulesengine.Rule;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class RulesEngine<T extends Rule> {
    private final Evaluating evaluator;
    private final Transforming transformer;
    private final Object rulesEngineMutex = new Object();
    private List<T> rules = new ArrayList();

    public RulesEngine(Evaluating evaluating, Transforming transforming) {
        this.evaluator = evaluating;
        this.transformer = transforming;
    }

    public List<T> evaluate(TokenFinder tokenFinder) {
        ArrayList arrayList;
        synchronized (this.rulesEngineMutex) {
            try {
                Context context = new Context(tokenFinder, this.evaluator, this.transformer);
                arrayList = new ArrayList();
                for (T t : this.rules) {
                    if (t.getEvaluable().evaluate(context).isSuccess()) {
                        arrayList.add(t);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public void replaceRules(List<T> list) {
        if (list == null) {
            return;
        }
        synchronized (this.rulesEngineMutex) {
            this.rules = new ArrayList(list);
        }
    }

    public void addRules(List<T> list) {
        synchronized (this.rulesEngineMutex) {
            this.rules.addAll(list);
        }
    }

    public List<T> getRules() {
        return new ArrayList(this.rules);
    }
}

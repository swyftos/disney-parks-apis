package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.rulesengine.ConditionEvaluator;
import com.adobe.marketing.mobile.rulesengine.RulesEngine;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class LaunchRulesEngine {
    static final String RULES_ENGINE_NAME = "name";
    private final List<Event> cachedEvents;
    private final ExtensionApi extensionApi;
    private boolean initialRulesReceived;
    private final LaunchRulesConsequence launchRulesConsequence;
    private final String name;
    private RuleReevaluationInterceptor reevaluationInterceptor;
    private final RulesEngine<LaunchRule> ruleRulesEngine;

    public LaunchRulesEngine(String str, ExtensionApi extensionApi) {
        this(str, extensionApi, new RulesEngine(new ConditionEvaluator(ConditionEvaluator.Option.CASE_INSENSITIVE), LaunchRuleTransformer.INSTANCE.createTransforming()), new LaunchRulesConsequence(extensionApi));
    }

    LaunchRulesEngine(String str, ExtensionApi extensionApi, RulesEngine<LaunchRule> rulesEngine, LaunchRulesConsequence launchRulesConsequence) {
        this.cachedEvents = new ArrayList();
        this.initialRulesReceived = false;
        if (StringUtils.isNullOrEmpty(str)) {
            throw new IllegalArgumentException("LaunchRulesEngine cannot have a null/empty name");
        }
        this.name = str;
        this.launchRulesConsequence = launchRulesConsequence;
        this.extensionApi = extensionApi;
        this.ruleRulesEngine = rulesEngine;
    }

    public void setRuleReevaluationInterceptor(RuleReevaluationInterceptor ruleReevaluationInterceptor) {
        this.reevaluationInterceptor = ruleReevaluationInterceptor;
    }

    public void replaceRules(List<LaunchRule> list) {
        if (list == null) {
            return;
        }
        this.ruleRulesEngine.replaceRules(list);
        this.extensionApi.dispatch(new Event.Builder(this.name, EventType.RULES_ENGINE, EventSource.REQUEST_RESET).setEventData(Collections.singletonMap(RULES_ENGINE_NAME, this.name)).build());
    }

    public void addRules(List<LaunchRule> list) {
        this.ruleRulesEngine.addRules(list);
    }

    public Event processEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Cannot evaluate null event.");
        }
        if (!this.initialRulesReceived) {
            handleCaching(event);
        }
        return processAndIntercept(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public List<RuleConsequence> evaluateEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Cannot evaluate null event.");
        }
        return this.launchRulesConsequence.evaluate(event, this.ruleRulesEngine.evaluate(new LaunchTokenFinder(event, this.extensionApi)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private Event processAndIntercept(Event event) {
        List<T> listEvaluate = this.ruleRulesEngine.evaluate(new LaunchTokenFinder(event, this.extensionApi));
        if (this.reevaluationInterceptor == null) {
            return this.launchRulesConsequence.process(event, listEvaluate);
        }
        List<LaunchRule> reevaluableRules = this.launchRulesConsequence.getReevaluableRules(listEvaluate);
        if (reevaluableRules.isEmpty()) {
            return this.launchRulesConsequence.process(event, listEvaluate);
        }
        List<LaunchRule> rulesToHoldForReevaluation = this.launchRulesConsequence.getRulesToHoldForReevaluation(listEvaluate);
        ArrayList arrayList = new ArrayList(listEvaluate);
        arrayList.removeAll(rulesToHoldForReevaluation);
        Event eventProcess = this.launchRulesConsequence.process(event, arrayList);
        triggerReEvaluation(eventProcess, reevaluableRules, arrayList, this.reevaluationInterceptor);
        return eventProcess;
    }

    private void triggerReEvaluation(final Event event, List<LaunchRule> list, final List<LaunchRule> list2, RuleReevaluationInterceptor ruleReevaluationInterceptor) {
        final LaunchTokenFinder launchTokenFinder = new LaunchTokenFinder(event, this.extensionApi);
        ruleReevaluationInterceptor.onReevaluationTriggered(event, list, new AdobeCallback() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngine$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                this.f$0.m116x7b4f8b04(launchTokenFinder, list2, event, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$triggerReEvaluation$0$com-adobe-marketing-mobile-launch-rulesengine-LaunchRulesEngine, reason: not valid java name */
    /* synthetic */ void m116x7b4f8b04(LaunchTokenFinder launchTokenFinder, List list, Event event, Boolean bool) {
        if (bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(this.ruleRulesEngine.evaluate(launchTokenFinder));
            arrayList.removeAll(list);
            this.launchRulesConsequence.process(event, arrayList);
        }
    }

    List<LaunchRule> getRules() {
        return this.ruleRulesEngine.getRules();
    }

    int getCachedEventCount() {
        return this.cachedEvents.size();
    }

    private void reprocessCachedEvents() {
        ArrayList arrayList = new ArrayList(this.cachedEvents);
        this.cachedEvents.clear();
        this.initialRulesReceived = true;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            processEvent((Event) it.next());
        }
    }

    private void handleCaching(Event event) {
        if (EventType.RULES_ENGINE.equals(event.getType()) && EventSource.REQUEST_RESET.equals(event.getSource()) && this.name.equals(DataReader.optString(event.getEventData(), RULES_ENGINE_NAME, ""))) {
            reprocessCachedEvents();
        } else {
            this.cachedEvents.add(event);
        }
    }
}

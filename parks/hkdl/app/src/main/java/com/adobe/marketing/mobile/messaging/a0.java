package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.ExtensionApi;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import uc.LaunchRule;
import uc.RuleConsequence;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class a0 {
    Map<o0, List<d0>> b;
    Map<o0, List<d0>> c;
    final Map<String, f0> a = new HashMap();
    final Map<n0, Map<o0, List<LaunchRule>>> d = new HashMap();

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[n0.values().length];
            a = iArr;
            try {
                iArr[n0.INAPP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[n0.DEFAULT_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[n0.CONTENT_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[n0.FEED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[n0.EVENT_HISTORY_OPERATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[n0.RULESET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[n0.JSON_CONTENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[n0.HTML_CONTENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    a0(Map<o0, List<d0>> map, List<o0> list, ExtensionApi extensionApi) {
        RuleConsequence ruleConsequence;
        j0 j0VarB;
        this.b = new HashMap();
        this.c = new HashMap();
        for (List<d0> list2 : map.values()) {
            Collections.sort(list2, new Comparator() { // from class: com.adobe.marketing.mobile.messaging.z
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Integer.compare(((d0) obj).e(), ((d0) obj2).e());
                }
            });
            for (d0 d0Var : list2) {
                if (d0Var != null) {
                    String strF = d0Var.f();
                    Iterator<o0> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            ed.t.a("Messaging", "ParsedPropositions", "Ignoring proposition where scope (%s) does not match one of the expected surfaces (%s).", strF, list.toString());
                            break;
                        }
                        if (it.next().c().equals(strF)) {
                            if (!y.d(d0Var.d())) {
                                o0 o0VarB = o0.b(strF);
                                j0 j0Var = d0Var.d().get(0);
                                int i = a.a[j0Var.k().ordinal()];
                                if (i != 2) {
                                    if (i == 6) {
                                        List<LaunchRule> listA = wc.j.a(JSONObjectInstrumentation.toString(new JSONObject(j0Var.h())), extensionApi);
                                        if (!y.d(listA)) {
                                            for (LaunchRule launchRule : listA) {
                                                List<RuleConsequence> listB = launchRule.b();
                                                if (y.d(listB) || (j0VarB = j0.b((ruleConsequence = listB.get(0)))) == null) {
                                                    break;
                                                }
                                                int i2 = a.a[j0VarB.k().ordinal()];
                                                if (i2 == 1 || i2 == 2) {
                                                    this.a.put(ruleConsequence.getId(), f0.a(d0Var));
                                                    this.c = y.f(o0VarB, d0Var, this.c);
                                                    b(launchRule, o0VarB, n0.INAPP);
                                                } else if (i2 == 3 || i2 == 4) {
                                                    this.a.put(ruleConsequence.getId(), f0.a(d0Var));
                                                    b(launchRule, o0VarB, n0.CONTENT_CARD);
                                                } else if (i2 == 5) {
                                                    b(launchRule, o0VarB, n0.EVENT_HISTORY_OPERATION);
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                    }
                                    if (i != 7 && i != 8) {
                                        break;
                                    }
                                }
                                this.b = y.f(o0VarB, d0Var, this.b);
                                break;
                            }
                            break;
                        }
                    }
                }
            }
        }
    }

    private void b(LaunchRule launchRule, o0 o0Var, n0 n0Var) {
        this.d.put(n0Var, l.z(o0Var, launchRule, this.d.get(n0Var) != null ? this.d.get(n0Var) : new HashMap<>()));
    }
}

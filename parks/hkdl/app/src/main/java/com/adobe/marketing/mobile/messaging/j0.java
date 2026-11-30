package com.adobe.marketing.mobile.messaging;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import com.adobe.marketing.mobile.Event;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import uc.RuleConsequence;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class j0 implements Serializable {
    private String a;
    private n0 b;
    private Map<String, Object> c;
    SoftReference<d0> d;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[n0.values().length];
            a = iArr;
            try {
                iArr[n0.HTML_CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[n0.JSON_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[n0.INAPP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[n0.FEED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[n0.CONTENT_CARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[n0.EVENT_HISTORY_OPERATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public j0(String str, n0 n0Var, Map<String, Object> map) throws p {
        if (td.m.a(str) || n0Var == null || map == null) {
            throw new p("Id, schema or itemData is missing");
        }
        this.a = str;
        this.b = n0Var;
        this.c = map;
    }

    private m0 a(n0 n0Var) {
        if (td.h.a(this.c)) {
            ed.t.e("Messaging", "PropositionItem", "Cannot decode content, PropositionItem data is null or empty.", new Object[0]);
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.c);
        switch (a.a[n0Var.ordinal()]) {
            case 1:
                return new j(jSONObject);
            case 2:
                return new m(jSONObject);
            case 3:
                return new k(jSONObject);
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return new i(jSONObject);
            case 5:
                return new e(jSONObject);
            case 6:
                return new h(jSONObject);
            default:
                return null;
        }
    }

    static j0 b(RuleConsequence ruleConsequence) {
        if (ruleConsequence == null) {
            return null;
        }
        Map<String, Object> mapA = ruleConsequence.a();
        if (td.h.a(mapA)) {
            return null;
        }
        return c(mapA);
    }

    static j0 c(Map<String, Object> map) {
        try {
            String strE = td.b.e(map, "id");
            n0 n0VarFromString = n0.fromString(td.b.e(map, "schema"));
            Map mapJ = td.b.j(Object.class, map, "data");
            if (!td.h.a(mapJ)) {
                return new j0(strE, n0VarFromString, mapJ);
            }
            ed.t.e("Messaging", "PropositionItem", "Cannot create PropositionItem, event data is null or empty.", new Object[0]);
            return null;
        } catch (p | td.c e) {
            ed.t.e("Messaging", "PropositionItem", "Exception caught while attempting to create a PropositionItem from an event data map: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static j0 d(Event event) {
        if (event == null || td.h.a(event.o())) {
            ed.t.e("Messaging", "PropositionItem", "fromRuleConsequenceEvent - Cannot create PropositionItem, event data is null or empty.", new Object[0]);
            return null;
        }
        Map mapV = td.b.v(Object.class, event.o(), "triggeredconsequence", null);
        if (td.h.a(mapV)) {
            ed.t.e("Messaging", "PropositionItem", "fromRuleConsequenceEvent - Cannot create PropositionItem, consequence is null or empty.", new Object[0]);
            return null;
        }
        if (!td.b.q(mapV, "type", "").equals("schema")) {
            ed.t.e("Messaging", "PropositionItem", "fromRuleConsequenceEvent - Cannot create PropositionItem, consequence is not of type 'schema'", new Object[0]);
            return null;
        }
        Map mapV2 = td.b.v(Object.class, mapV, "detail", null);
        if (!td.h.a(mapV2)) {
            return c(mapV2);
        }
        ed.t.e("Messaging", "PropositionItem", "fromRuleConsequenceEvent - Cannot create PropositionItem, consequence detail is null or empty.", new Object[0]);
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        this.a = objectInputStream.readUTF();
        this.b = n0.fromString(objectInputStream.readUTF());
        this.c = (Map) objectInputStream.readObject();
        this.d = new SoftReference<>((d0) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.a);
        objectOutputStream.writeUTF(this.b.toString());
        objectOutputStream.writeObject(this.c);
        objectOutputStream.writeObject(this.d.get());
    }

    public e e() {
        n0 n0Var = this.b;
        n0 n0Var2 = n0.CONTENT_CARD;
        if (!n0Var.equals(n0Var2)) {
            return null;
        }
        e eVar = (e) a(n0Var2);
        if (eVar != null) {
            eVar.a = this;
        }
        return eVar;
    }

    h f() {
        n0 n0Var = this.b;
        n0 n0Var2 = n0.EVENT_HISTORY_OPERATION;
        if (n0Var.equals(n0Var2)) {
            return (h) a(n0Var2);
        }
        return null;
    }

    public k g() {
        n0 n0Var = this.b;
        n0 n0Var2 = n0.INAPP;
        if (n0Var.equals(n0Var2)) {
            return (k) a(n0Var2);
        }
        return null;
    }

    public Map<String, Object> h() {
        return this.c;
    }

    public String i() {
        return this.a;
    }

    d0 j() {
        return this.d.get();
    }

    public n0 k() {
        return this.b;
    }

    Map<String, Object> l() {
        HashMap map = new HashMap();
        if (td.h.a(this.c)) {
            ed.t.e("Messaging", "PropositionItem", "PropositionItem content is null or empty, cannot create event data map.", new Object[0]);
            return map;
        }
        map.put("id", this.a);
        map.put("schema", this.b.toString());
        map.put("data", this.c);
        return map;
    }
}

package com.launchdarkly.sdk;

import com.coroutines.MMEConstants;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(LDContextTypeAdapter.class)
public final class LDContext implements com.launchdarkly.sdk.json.c {
    static final String ATTR_ANONYMOUS = "anonymous";
    static final String ATTR_KEY = "key";
    static final String ATTR_KIND = "kind";
    static final String ATTR_NAME = "name";
    final boolean anonymous;
    final b attributes;
    final String error;
    final String fullyQualifiedKey;
    final String key;
    final d kind;
    final LDContext[] multiContexts;
    final String name;
    final List<AttributeRef> privateAttributes;

    private static class a implements Comparator<LDContext> {
        static final a a = new a();

        private a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(LDContext lDContext, LDContext lDContext2) {
            return lDContext.o().compareTo(lDContext2.o());
        }
    }

    private LDContext(d dVar, LDContext[] lDContextArr, String str, String str2, String str3, b bVar, boolean z, List<AttributeRef> list) {
        this.error = null;
        this.kind = dVar == null ? d.b : dVar;
        this.multiContexts = lDContextArr;
        this.key = str;
        this.fullyQualifiedKey = str2;
        this.name = str3;
        this.attributes = bVar;
        this.anonymous = z;
        this.privateAttributes = list;
    }

    public static c a(d dVar, String str) {
        return new c(dVar, str);
    }

    public static c b(String str) {
        return a(d.b, str);
    }

    public static c c(LDContext lDContext) {
        return new c().c(lDContext);
    }

    static LDContext d(LDContext[] lDContextArr) {
        ArrayList<String> arrayList = null;
        boolean z = false;
        for (int i = 0; i < lDContextArr.length; i++) {
            LDContext lDContext = lDContextArr[i];
            if (lDContext.w()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (Objects.equals(lDContextArr[i2].o(), lDContext.o())) {
                        z = true;
                        break;
                    }
                }
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lDContext.i());
            }
        }
        if (z) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add("multi-kind context cannot have same kind more than once");
        }
        if (arrayList != null) {
            StringBuilder sb = new StringBuilder();
            for (String str : arrayList) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(str);
            }
            return g(sb.toString());
        }
        Arrays.sort(lDContextArr, a.a);
        StringBuilder sb2 = new StringBuilder();
        for (LDContext lDContext2 : lDContextArr) {
            if (sb2.length() != 0) {
                sb2.append(':');
            }
            sb2.append(lDContext2.o().toString());
            sb2.append(':');
            sb2.append(f(lDContext2.n()));
        }
        return new LDContext(d.c, lDContextArr, MMEConstants.EMPTY, sb2.toString(), null, null, false, null);
    }

    static LDContext e(d dVar, String str, String str2, b bVar, boolean z, List<AttributeRef> list, boolean z2) {
        String str3;
        String strE;
        if (dVar != null && (strE = dVar.e()) != null) {
            return g(strE);
        }
        if (str == null || (str.isEmpty() && !z2)) {
            return g("context key must not be null or empty");
        }
        if (dVar.c()) {
            str3 = str;
        } else {
            str3 = dVar.toString() + ":" + f(str);
        }
        return new LDContext(dVar, null, str, str3, str2, bVar, z, list);
    }

    private static String f(String str) {
        return str.replace("%", "%25").replace(":", "%3A");
    }

    static LDContext g(String str) {
        return new LDContext(str);
    }

    private LDValue s(String str) {
        LDValue lDValueC;
        str.getClass();
        switch (str) {
            case "anonymous":
                return LDValue.u(this.anonymous);
            case "key":
                return this.multiContexts == null ? LDValue.t(this.key) : LDValue.v();
            case "kind":
                return LDValue.t(this.kind.toString());
            case "name":
                return LDValue.t(this.name);
            default:
                b bVar = this.attributes;
                return (bVar == null || (lDValueC = bVar.c(str)) == null) ? LDValue.v() : lDValueC;
        }
    }

    public static e x() {
        return new e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LDContext)) {
            return false;
        }
        LDContext lDContext = (LDContext) obj;
        if (!Objects.equals(this.error, lDContext.error)) {
            return false;
        }
        if (this.error != null) {
            return true;
        }
        if (!Objects.equals(this.kind, lDContext.kind)) {
            return false;
        }
        if (!v()) {
            if (!Objects.equals(this.key, lDContext.key) || !Objects.equals(this.name, lDContext.name) || this.anonymous != lDContext.anonymous || !Objects.equals(this.attributes, lDContext.attributes) || r() != lDContext.r()) {
                return false;
            }
            List<AttributeRef> list = this.privateAttributes;
            if (list != null) {
                for (AttributeRef attributeRef : list) {
                    Iterator<AttributeRef> it = lDContext.privateAttributes.iterator();
                    while (it.hasNext()) {
                        if (it.next().equals(attributeRef)) {
                        }
                    }
                    return false;
                }
            }
            return true;
        }
        if (this.multiContexts.length != lDContext.multiContexts.length) {
            return false;
        }
        int i = 0;
        while (true) {
            LDContext[] lDContextArr = this.multiContexts;
            if (i >= lDContextArr.length) {
                return true;
            }
            if (!Objects.equals(lDContextArr[i], lDContext.multiContexts[i])) {
                return false;
            }
            i++;
        }
    }

    public Iterable<String> h() {
        b bVar = this.attributes;
        return bVar == null ? Collections.EMPTY_LIST : bVar.a().keySet();
    }

    public int hashCode() {
        int iHash = Objects.hash(this.error, this.kind, this.key, this.name, Boolean.valueOf(this.anonymous));
        LDContext[] lDContextArr = this.multiContexts;
        if (lDContextArr != null) {
            for (LDContext lDContext : lDContextArr) {
                iHash = (iHash * 17) + lDContext.hashCode();
            }
        }
        b bVar = this.attributes;
        if (bVar != null) {
            iHash = (iHash * 17) + bVar.hashCode();
        }
        List<AttributeRef> list = this.privateAttributes;
        if (list != null) {
            AttributeRef[] attributeRefArr = (AttributeRef[]) list.toArray(new AttributeRef[list.size()]);
            Arrays.sort(attributeRefArr);
            for (AttributeRef attributeRef : attributeRefArr) {
                iHash = (iHash * 17) + attributeRef.hashCode();
            }
        }
        return iHash;
    }

    public String i() {
        return this.error;
    }

    public String j() {
        return this.fullyQualifiedKey;
    }

    public LDContext k(int i) {
        LDContext[] lDContextArr = this.multiContexts;
        if (lDContextArr == null) {
            if (i == 0) {
                return this;
            }
            return null;
        }
        if (i < 0 || i >= lDContextArr.length) {
            return null;
        }
        return lDContextArr[i];
    }

    public LDContext l(d dVar) {
        if (dVar == null) {
            dVar = d.b;
        }
        LDContext[] lDContextArr = this.multiContexts;
        if (lDContextArr == null) {
            if (dVar.equals(this.kind)) {
                return this;
            }
            return null;
        }
        for (LDContext lDContext : lDContextArr) {
            if (dVar.equals(lDContext.kind)) {
                return lDContext;
            }
        }
        return null;
    }

    public int m() {
        if (this.error != null) {
            return 0;
        }
        LDContext[] lDContextArr = this.multiContexts;
        if (lDContextArr == null) {
            return 1;
        }
        return lDContextArr.length;
    }

    public String n() {
        return this.key;
    }

    public d o() {
        return this.kind;
    }

    public String p() {
        return this.name;
    }

    public AttributeRef q(int i) {
        List<AttributeRef> list = this.privateAttributes;
        if (list != null && i >= 0 && i < list.size()) {
            return this.privateAttributes.get(i);
        }
        return null;
    }

    public int r() {
        List<AttributeRef> list = this.privateAttributes;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public LDValue t(String str) {
        return s(str);
    }

    public String toString() {
        if (w()) {
            return com.launchdarkly.sdk.json.d.b(this);
        }
        return "(invalid LDContext: " + i() + ")";
    }

    public boolean u() {
        return this.anonymous;
    }

    public boolean v() {
        return this.multiContexts != null;
    }

    public boolean w() {
        return this.error == null;
    }

    private LDContext(String str) {
        this.error = str;
        this.kind = null;
        this.multiContexts = null;
        this.key = MMEConstants.EMPTY;
        this.fullyQualifiedKey = MMEConstants.EMPTY;
        this.name = null;
        this.attributes = null;
        this.anonymous = false;
        this.privateAttributes = null;
    }
}

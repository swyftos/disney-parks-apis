package qp0;

import io.jsonwebtoken.Claims;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import rp0.k;
import vp0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class b {
    private Map<String, Object> a;
    private String b;

    private b(String str, k kVar) throws rp0.c {
        this.b = str;
        try {
            this.a = new LinkedHashMap(ip0.a.a(str));
        } catch (g e) {
            throw new rp0.c("Unable to parse what was expected to be the JWT Claim Set JSON: \"" + str + "\"", new rp0.b.a(16, "Invalid JSON."), e, kVar);
        }
    }

    private String a(ClassCastException classCastException, Object obj) {
        return "(" + obj + " - " + classCastException.getMessage() + ")";
    }

    public static b q(String str, k kVar) throws rp0.c {
        return new b(str, kVar);
    }

    private List<String> r(List list, String str) throws c {
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            try {
                arrayList.add((String) obj);
            } catch (ClassCastException e) {
                throw new c("The array value of the '" + str + "' claim contains non string values " + a(e, obj), e);
            }
        }
        return arrayList;
    }

    public List<String> b() throws c {
        Object obj = this.a.get(Claims.AUDIENCE);
        if (obj instanceof String) {
            return Collections.singletonList((String) obj);
        }
        if ((obj instanceof List) || obj == null) {
            return r((List) obj, Claims.AUDIENCE);
        }
        throw new c("The value of the 'aud' claim is not an array of strings or a single string value.");
    }

    public Object c(String str) {
        return this.a.get(str);
    }

    public <T> T d(String str, Class<T> cls) throws c {
        Object obj = this.a.get(str);
        try {
            return cls.cast(obj);
        } catch (ClassCastException e) {
            throw new c("The value of the '" + str + "' claim is not the expected type " + a(e, obj), e);
        }
    }

    public Map<String, Object> e() {
        return f(null);
    }

    public Map<String, Object> f(Set<String> set) {
        if (set == null) {
            set = Collections.EMPTY_SET;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.a);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            linkedHashMap.remove(it.next());
        }
        return linkedHashMap;
    }

    public d g() throws c {
        return l(Claims.EXPIRATION);
    }

    public d h() throws c {
        return l(Claims.ISSUED_AT);
    }

    public String i() throws c {
        return (String) d(Claims.ISSUER, String.class);
    }

    public String j() throws c {
        return (String) d(Claims.ID, String.class);
    }

    public d k() throws c {
        return l(Claims.NOT_BEFORE);
    }

    public d l(String str) throws c {
        Number number = (Number) d(str, Number.class);
        if (number != null) {
            return d.b(number.longValue());
        }
        return null;
    }

    public String m() {
        return this.b;
    }

    public String n() throws c {
        return (String) d(Claims.SUBJECT, String.class);
    }

    public boolean o() {
        return p(Claims.AUDIENCE);
    }

    public boolean p(String str) {
        return c(str) != null;
    }

    public String toString() {
        return "JWT Claims Set:" + this.a;
    }
}

package com.github.jknack.handlebars;

import java.lang.reflect.Array;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class Context {
    private static final String MUSTACHE_THIS = ".";
    private static final String PARENT = "..";
    private static final String PARENT_ATTR = "../";
    private static final String PATH_SEPARATOR = "./";
    private static final String THIS = "this";
    private Map<String, Object> data;
    private Context extendedContext;
    private Object model;
    private Context parent;
    private ValueResolver resolver;
    private static final Object NULL = new Object();
    private static final Pattern IDX = Pattern.compile("\\[((.)+)\\]");
    private static final Pattern INT = Pattern.compile("\\d+");
    public static final String PARTIALS = Context.class.getName() + "#partials";
    public static final String INVOCATION_STACK = Context.class.getName() + "#invocationStack";
    public static final String PARAM_SIZE = Context.class.getName() + "#paramSize";

    private static class CompositeValueResolver implements ValueResolver {
        private ValueResolver[] resolvers;

        public CompositeValueResolver(ValueResolver... valueResolverArr) {
            this.resolvers = valueResolverArr;
        }

        @Override // com.github.jknack.handlebars.ValueResolver
        public Object resolve(Object obj, String str) {
            for (ValueResolver valueResolver : this.resolvers) {
                Object objResolve = valueResolver.resolve(obj, str);
                if (objResolve != UNRESOLVED) {
                    return objResolve == null ? Context.NULL : objResolve;
                }
            }
            return null;
        }

        @Override // com.github.jknack.handlebars.ValueResolver
        public Object resolve(Object obj) {
            for (ValueResolver valueResolver : this.resolvers) {
                Object objResolve = valueResolver.resolve(obj);
                if (objResolve != UNRESOLVED) {
                    return objResolve == null ? Context.NULL : objResolve;
                }
            }
            return null;
        }

        @Override // com.github.jknack.handlebars.ValueResolver
        public Set<Map.Entry<String, Object>> propertySet(Object obj) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (ValueResolver valueResolver : this.resolvers) {
                linkedHashSet.addAll(valueResolver.propertySet(obj));
            }
            return linkedHashSet;
        }
    }

    public static final class Builder {
        private Context context;

        private Builder(Context context, Object obj) {
            this.context = Context.child(context, obj);
        }

        private Builder(Object obj) {
            this.context = Context.root(obj);
        }

        public Builder combine(String str, Object obj) {
            this.context.combine(str, obj);
            return this;
        }

        public Builder combine(Map<String, ?> map) {
            this.context.combine(map);
            return this;
        }

        public Builder resolver(ValueResolver... valueResolverArr) {
            Validate.notEmpty(valueResolverArr, "At least one value-resolver must be present.", new Object[0]);
            this.context.setResolver(new CompositeValueResolver(valueResolverArr));
            return this;
        }

        public Context build() {
            if (this.context.resolver == null) {
                if (this.context.parent == null) {
                    this.context.setResolver(new CompositeValueResolver(ValueResolver.VALUE_RESOLVERS));
                } else {
                    Context context = this.context;
                    context.resolver = context.parent.resolver;
                }
                if (this.context.extendedContext != null) {
                    this.context.extendedContext.resolver = this.context.resolver;
                }
            }
            return this.context;
        }
    }

    protected Context(Object obj) {
        if (obj instanceof Context) {
            throw new IllegalArgumentException("Invalid model type:" + obj.getClass().getName());
        }
        this.model = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Context root(Object obj) {
        Context context = new Context(obj);
        context.extendedContext = new Context(new HashMap());
        context.parent = null;
        HashMap map = new HashMap();
        context.data = map;
        map.put(PARTIALS, new HashMap());
        context.data.put(INVOCATION_STACK, new LinkedList());
        return context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Context child(Context context, Object obj) {
        Validate.notNull(context, "A parent context is required.", new Object[0]);
        Context context2 = new Context(obj);
        context2.extendedContext = new Context(new HashMap());
        context2.parent = context;
        context2.data = context.data;
        return context2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void combine(String str, Object obj) {
        Validate.notEmpty(str, "The variable's name is required.", new Object[0]);
        ((Map) this.extendedContext.model).put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void combine(Map<String, ?> map) {
        ((Map) this.extendedContext.model).putAll(map);
    }

    public <T> T data(String str) {
        return (T) this.data.get(str);
    }

    public Context data(String str, Object obj) {
        Validate.notEmpty(str, "The attribute's name is required.", new Object[0]);
        this.data.put(str, obj);
        return this;
    }

    public Context data(Map<String, ?> map) {
        Validate.notNull(map, "The attributes are required.", new Object[0]);
        this.data.putAll(map);
        return this;
    }

    public Object model() {
        return this.model;
    }

    public Context parent() {
        return this.parent;
    }

    public Set<Map.Entry<String, Object>> propertySet(Object obj) {
        if (obj == null) {
            return Collections.emptySet();
        }
        if (obj instanceof Context) {
            return this.resolver.propertySet(((Context) obj).model);
        }
        return this.resolver.propertySet(obj);
    }

    public Set<Map.Entry<String, Object>> propertySet() {
        return propertySet(this.model);
    }

    public Object get(String str) {
        if (MUSTACHE_THIS.equals(str) || THIS.equals(str)) {
            return internalGet(this.model);
        }
        if (str.equals(PARENT)) {
            Context context = this.parent;
            if (context == null) {
                return null;
            }
            return internalGet(context.model);
        }
        if (str.startsWith(PARENT_ATTR)) {
            Context context2 = this.parent;
            if (context2 == null) {
                return null;
            }
            return context2.get(str.substring(PARENT_ATTR.length()));
        }
        String[] path = toPath(str);
        Object objInternalGet = internalGet(path);
        if (objInternalGet == null) {
            objInternalGet = get(this.extendedContext, str);
            if (objInternalGet == null && this.data != null) {
                String strSubstring = str.charAt(0) == '@' ? str.substring(1) : str;
                Object obj = this.data.get(strSubstring);
                if (obj != null || path.length <= 1) {
                    objInternalGet = obj;
                } else {
                    Context contextBuild = newBuilder(this.data).resolver(this.resolver).build();
                    contextBuild.data = null;
                    objInternalGet = contextBuild.get(strSubstring);
                    contextBuild.destroy();
                }
            }
            if (objInternalGet == null && !path[0].equals(THIS)) {
                objInternalGet = get(this.parent, str);
            }
        }
        if (objInternalGet == NULL) {
            return null;
        }
        return objInternalGet;
    }

    private Object get(Context context, String str) {
        if (context == null) {
            return null;
        }
        return context.get(str);
    }

    private String[] toPath(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, PATH_SEPARATOR);
        int iCountTokens = stringTokenizer.countTokens();
        int i = 0;
        if (iCountTokens == 1) {
            return new String[]{str};
        }
        String[] strArr = new String[iCountTokens];
        while (stringTokenizer.hasMoreTokens()) {
            strArr[i] = stringTokenizer.nextToken();
            i++;
        }
        return strArr;
    }

    private Object internalGet(Object obj) {
        Object objResolve = this.resolver.resolve(obj);
        return objResolve == null ? obj : objResolve;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    private Object internalGet(String... strArr) {
        Object objResolve = this.model;
        for (?? Equals = strArr[0].equals(THIS); Equals < strArr.length - 1; Equals++) {
            objResolve = resolve(objResolve, strArr[Equals]);
            if (objResolve == null) {
                return null;
            }
        }
        Object objResolve2 = resolve(objResolve, strArr[strArr.length - 1]);
        return (objResolve2 != null || objResolve == this.model) ? objResolve2 : NULL;
    }

    private Object resolve(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        Matcher matcher = IDX.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            if (INT.matcher(strGroup).matches()) {
                int i = Integer.parseInt(strGroup);
                try {
                    if (obj instanceof List) {
                        return ((List) obj).get(i);
                    }
                    if (obj.getClass().isArray()) {
                        return Array.get(obj, i);
                    }
                } catch (IndexOutOfBoundsException unused) {
                    return null;
                }
            }
            return this.resolver.resolve(obj, strGroup);
        }
        return this.resolver.resolve(obj, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResolver(ValueResolver valueResolver) {
        this.resolver = valueResolver;
        this.extendedContext.resolver = valueResolver;
    }

    public void destroy() {
        Map<String, Object> map;
        this.model = null;
        if (this.parent == null && (map = this.data) != null) {
            map.clear();
        }
        Context context = this.extendedContext;
        if (context != null) {
            context.destroy();
        }
        this.parent = null;
        this.resolver = null;
        this.data = null;
    }

    public String toString() {
        return String.valueOf(this.model);
    }

    public static Builder newBuilder(Context context, Object obj) {
        Validate.notNull(context, "The parent context is required.", new Object[0]);
        return new Builder(obj);
    }

    public static Builder newBuilder(Object obj) {
        return new Builder(obj);
    }

    public static Context newContext(Context context, Object obj) {
        return newBuilder(context, obj).build();
    }

    public static Context newContext(Object obj) {
        return newBuilder(obj).build();
    }
}

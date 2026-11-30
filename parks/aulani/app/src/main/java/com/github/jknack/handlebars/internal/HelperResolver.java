package com.github.jknack.handlebars.internal;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.HelperRegistry;
import com.github.jknack.handlebars.TagType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
abstract class HelperResolver extends BaseTemplate {
    private static final Object[] PARAMS = new Object[0];
    protected final Handlebars handlebars;
    protected List<Object> params = Collections.emptyList();
    private Map<String, Object> hash = Collections.emptyMap();

    public HelperResolver(Handlebars handlebars) {
        this.handlebars = (Handlebars) Validate.notNull(handlebars, "The handlebars can't be null.", new Object[0]);
    }

    protected Map<String, Object> hash(Context context) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : this.hash.entrySet()) {
            linkedHashMap.put(entry.getKey(), ParamType.parse(context, entry.getValue()));
        }
        return linkedHashMap;
    }

    protected Object[] params(Context context) throws IOException {
        if (this.params.size() <= 1) {
            return PARAMS;
        }
        Object[] objArr = new Object[this.params.size() - 1];
        for (int i = 1; i < this.params.size(); i++) {
            Object obj = this.params.get(i);
            Object obj2 = ParamType.parse(context, obj);
            int i2 = i - 1;
            if (obj2 != null || !this.handlebars.stringParams()) {
                obj = obj2;
            }
            objArr[i2] = obj;
        }
        return objArr;
    }

    protected Object determineContext(Context context) throws IOException {
        if (this.params.size() == 0) {
            return context.model();
        }
        return ParamType.parse(context, this.params.get(0));
    }

    protected Object transform(Object obj) {
        return Transformer.transform(obj);
    }

    protected Helper<Object> helper(String str) {
        Helper<Object> helper = this.handlebars.helper(str);
        if (helper != null || (this.params.size() <= 0 && this.hash.size() <= 0)) {
            return helper;
        }
        Helper<Object> helper2 = this.handlebars.helper(HelperRegistry.HELPER_MISSING);
        if (helper2 != null) {
            return helper2;
        }
        throw new IllegalArgumentException("could not find helper: '" + str + "'");
    }

    public HelperResolver hash(Map<String, Object> map) {
        if (map == null || map.size() == 0) {
            this.hash = Collections.emptyMap();
            return this;
        }
        this.hash = new LinkedHashMap(map);
        return this;
    }

    public HelperResolver params(List<Object> list) {
        if (list == null || list.size() == 0) {
            this.params = Collections.emptyList();
            return this;
        }
        this.params = new ArrayList(list);
        return this;
    }

    protected String paramsToString() {
        if (this.params.size() > 0) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : this.params) {
                if (obj instanceof BaseTemplate) {
                    sb.append(((BaseTemplate) obj).text()).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                } else {
                    sb.append(obj).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
            }
            sb.setLength(sb.length() - MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR.length());
            return sb.toString();
        }
        return "";
    }

    protected String hashToString() {
        if (this.hash.size() > 0) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Object> entry : this.hash.entrySet()) {
                sb.append(entry.getKey()).append("=").append(entry.getValue()).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            sb.setLength(sb.length() - MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR.length());
            return sb.toString();
        }
        return "";
    }

    @Override // com.github.jknack.handlebars.internal.BaseTemplate
    protected void collect(Collection<String> collection, TagType tagType) {
        for (Object obj : this.params) {
            if (obj instanceof Variable) {
                ((Variable) obj).collect(collection, tagType);
            }
        }
    }
}

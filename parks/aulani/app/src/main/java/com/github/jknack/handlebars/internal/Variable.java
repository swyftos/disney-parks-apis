package com.github.jknack.handlebars.internal;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.EscapingStrategy;
import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.HelperRegistry;
import com.github.jknack.handlebars.Lambda;
import com.github.jknack.handlebars.Options;
import com.github.jknack.handlebars.TagType;
import com.github.jknack.handlebars.Template;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class Variable extends HelperResolver {
    private final Object constant;
    private String endDelimiter;
    private EscapingStrategy escapingStrategy;
    private final String name;
    private String startDelimiter;
    private final TagType type;

    public Variable(Handlebars handlebars, String str, TagType tagType, List<Object> list, Map<String, Object> map) {
        this(handlebars, str, null, tagType, list, map);
    }

    public Variable(Handlebars handlebars, String str, Object obj, TagType tagType, List<Object> list, Map<String, Object> map) {
        super(handlebars);
        this.escapingStrategy = handlebars.getEscapingStrategy();
        this.name = str.trim();
        this.constant = obj;
        this.type = tagType;
        params(list);
        hash(map);
    }

    public Variable(Handlebars handlebars, String str, Object obj, TagType tagType) {
        this(handlebars, str, obj, tagType, Collections.EMPTY_LIST, Collections.EMPTY_MAP);
    }

    public String name() {
        return this.name;
    }

    @Override // com.github.jknack.handlebars.internal.BaseTemplate
    protected void merge(Context context, Writer writer) throws IOException {
        Helper<Object> helper;
        Helper<Object> helper2 = helper(this.name);
        if (helper2 != null) {
            Options optionsBuild = new Options.Builder(this.handlebars, this.name, this.type, context, empty(this)).setParams(params(context)).setHash(hash(context)).build();
            optionsBuild.data(Context.PARAM_SIZE, Integer.valueOf(this.params.size()));
            CharSequence charSequenceApply = helper2.apply(determineContext(context), optionsBuild);
            if (escape(charSequenceApply)) {
                writer.append((CharSequence) this.escapingStrategy.escape(charSequenceApply));
                return;
            } else {
                if (charSequenceApply != null) {
                    writer.append(charSequenceApply);
                    return;
                }
                return;
            }
        }
        Object objMerge = this.constant;
        if (objMerge == null) {
            objMerge = context.get(this.name);
        }
        if (objMerge == null && (helper = helper(HelperRegistry.HELPER_MISSING)) != null) {
            objMerge = helper.apply(determineContext(context), new Options.Builder(this.handlebars, this.name, this.type, context, empty(this)).setParams(params(context)).setHash(hash(context)).build());
        }
        if (objMerge != null) {
            if (objMerge instanceof Lambda) {
                objMerge = Lambdas.merge(this.handlebars, (Lambda) objMerge, context, this);
            }
            String string = objMerge.toString();
            if (escape(objMerge)) {
                writer.append((CharSequence) this.escapingStrategy.escape(string));
            } else {
                writer.append((CharSequence) string);
            }
        }
    }

    private static Template empty(Variable variable) {
        return new ForwardingTemplate(variable) { // from class: com.github.jknack.handlebars.internal.Variable.1
            @Override // com.github.jknack.handlebars.internal.ForwardingTemplate, com.github.jknack.handlebars.Template
            public void apply(Context context, Writer writer) throws IOException {
            }

            @Override // com.github.jknack.handlebars.internal.ForwardingTemplate, com.github.jknack.handlebars.Template
            public void apply(Object obj, Writer writer) throws IOException {
            }

            @Override // com.github.jknack.handlebars.internal.ForwardingTemplate, com.github.jknack.handlebars.Template
            public String apply(Context context) throws IOException {
                return "";
            }

            @Override // com.github.jknack.handlebars.internal.ForwardingTemplate, com.github.jknack.handlebars.Template
            public String apply(Object obj) throws IOException {
                return "";
            }
        };
    }

    @Override // com.github.jknack.handlebars.internal.HelperResolver, com.github.jknack.handlebars.internal.BaseTemplate
    protected void collect(Collection<String> collection, TagType tagType) {
        if (this.type == tagType) {
            collection.add(this.name);
        }
        super.collect(collection, tagType);
    }

    private boolean escape(Object obj) {
        return !(obj instanceof Handlebars.SafeString) && this.type == TagType.VAR;
    }

    @Override // com.github.jknack.handlebars.Template
    public String text() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.startDelimiter).append(this.name);
        String strParamsToString = paramsToString();
        if (strParamsToString.length() > 0) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(strParamsToString);
        }
        String strHashToString = hashToString();
        if (strHashToString.length() > 0) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(strHashToString);
        }
        return sb.append(this.endDelimiter).toString();
    }

    public Variable endDelimiter(String str) {
        this.endDelimiter = str;
        return this;
    }

    public Variable startDelimiter(String str) {
        this.startDelimiter = str;
        return this;
    }

    public String startDelimiter() {
        return this.startDelimiter;
    }

    public String endDelimiter() {
        return this.endDelimiter;
    }
}

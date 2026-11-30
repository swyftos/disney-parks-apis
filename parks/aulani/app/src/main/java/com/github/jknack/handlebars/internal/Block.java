package com.github.jknack.handlebars.internal;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Lambda;
import com.github.jknack.handlebars.Options;
import com.github.jknack.handlebars.TagType;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.helper.EachHelper;
import com.github.jknack.handlebars.helper.IfHelper;
import com.github.jknack.handlebars.helper.UnlessHelper;
import com.github.jknack.handlebars.helper.WithHelper;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class Block extends HelperResolver {
    private Template body;
    private String endDelimiter;
    private Template inverse;
    private String inverseLabel;
    private final boolean inverted;
    private final String name;
    private String startDelimiter;
    private final String type;

    public Block(Handlebars handlebars, String str, boolean z, List<Object> list, Map<String, Object> map) {
        super(handlebars);
        this.name = (String) Validate.notNull(str, "The name is required.", new Object[0]);
        this.inverted = z;
        this.type = z ? "^" : "#";
        params(list);
        hash(map);
    }

    @Override // com.github.jknack.handlebars.internal.BaseTemplate
    protected void merge(Context context, Writer writer) throws IOException {
        Context context2;
        String str;
        Object objTransform;
        Context context3;
        if (this.body == null) {
            return;
        }
        Helper<Object> helper = helper(this.name);
        Template templateCompile = this.body;
        if (helper == null) {
            Object objTransform2 = transform(context.get(this.name));
            if (this.inverted) {
                str = UnlessHelper.NAME;
            } else if (objTransform2 instanceof Iterable) {
                str = EachHelper.NAME;
            } else {
                if (objTransform2 instanceof Boolean) {
                    str = IfHelper.NAME;
                } else {
                    if (objTransform2 instanceof Lambda) {
                        context2 = context;
                        templateCompile = Lambdas.compile(this.handlebars, (Lambda) objTransform2, context2, templateCompile, this.startDelimiter, this.endDelimiter);
                        context = context2;
                    } else {
                        context2 = context;
                        context = Context.newContext(context2, objTransform2);
                    }
                    str = WithHelper.NAME;
                }
                context3 = context;
                objTransform = objTransform2;
                helper = this.handlebars.helper(str);
            }
            context2 = context;
            context3 = context;
            objTransform = objTransform2;
            helper = this.handlebars.helper(str);
        } else {
            context2 = context;
            str = this.name;
            objTransform = transform(determineContext(context2));
            context3 = context2;
        }
        Options.Builder builder = new Options.Builder(this.handlebars, str, TagType.SECTION, context3, templateCompile);
        Template template = this.inverse;
        if (template == null) {
            template = Template.EMPTY;
        }
        Options optionsBuild = builder.setInverse(template).setParams(params(context3)).setHash(hash(context2)).build();
        optionsBuild.data(Context.PARAM_SIZE, Integer.valueOf(this.params.size()));
        CharSequence charSequenceApply = helper.apply(objTransform, optionsBuild);
        if (StringUtils.isEmpty(charSequenceApply)) {
            return;
        }
        writer.append(charSequenceApply);
    }

    public String name() {
        return this.name;
    }

    public boolean inverted() {
        return this.inverted;
    }

    public Block body(Template template) {
        this.body = (Template) Validate.notNull(template, "The template's body is required.", new Object[0]);
        return this;
    }

    public Template inverse(String str, Template template) {
        Validate.notNull(str, "The inverseLabel can't be null.", new Object[0]);
        Validate.isTrue(str.equals("^") || str.equals("else"), "The inverseLabel must be one of '^' or 'else'.", new Object[0]);
        this.inverseLabel = str;
        this.inverse = (Template) Validate.notNull(template, "The inverse's template is required.", new Object[0]);
        return this;
    }

    public Template inverse() {
        return this.inverse;
    }

    public Block endDelimiter(String str) {
        this.endDelimiter = str;
        return this;
    }

    public Block startDelimiter(String str) {
        this.startDelimiter = str;
        return this;
    }

    public Template body() {
        return this.body;
    }

    @Override // com.github.jknack.handlebars.Template
    public String text() {
        return text(true);
    }

    private String text(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.startDelimiter).append(this.type).append(this.name);
        String strParamsToString = paramsToString();
        if (strParamsToString.length() > 0) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(strParamsToString);
        }
        String strHashToString = hashToString();
        if (strHashToString.length() > 0) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(strHashToString);
        }
        sb.append(this.endDelimiter);
        if (z) {
            Template template = this.body;
            sb.append(template == null ? "" : template.text());
            sb.append(this.inverse != null ? "{{" + this.inverseLabel + "}}" + this.inverse.text() : "");
        } else {
            sb.append("\n...\n");
        }
        sb.append(this.startDelimiter).append('/').append(this.name).append(this.endDelimiter);
        return sb.toString();
    }

    public String startDelimiter() {
        return this.startDelimiter;
    }

    public String endDelimiter() {
        return this.endDelimiter;
    }

    @Override // com.github.jknack.handlebars.internal.BaseTemplate, com.github.jknack.handlebars.Template
    public List<String> collect(TagType... tagTypeArr) {
        if (this.body != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(super.collect(tagTypeArr));
            linkedHashSet.addAll(this.body.collect(tagTypeArr));
            return new ArrayList(linkedHashSet);
        }
        return super.collect(tagTypeArr);
    }

    @Override // com.github.jknack.handlebars.internal.HelperResolver, com.github.jknack.handlebars.internal.BaseTemplate
    protected void collect(Collection<String> collection, TagType tagType) {
        if (tagType == TagType.SECTION) {
            collection.add(this.name);
        }
        super.collect(collection, tagType);
    }
}

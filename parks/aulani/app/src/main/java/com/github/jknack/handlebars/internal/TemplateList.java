package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.TagType;
import com.github.jknack.handlebars.Template;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class TemplateList extends BaseTemplate implements Iterable<Template> {
    private final List<Template> nodes = new LinkedList();

    TemplateList() {
    }

    public boolean add(Template template) {
        this.nodes.add(template);
        return true;
    }

    @Override // com.github.jknack.handlebars.internal.BaseTemplate
    protected void merge(Context context, Writer writer) throws IOException {
        Iterator<Template> it = this.nodes.iterator();
        while (it.hasNext()) {
            it.next().apply(context, writer);
        }
    }

    @Override // com.github.jknack.handlebars.Template
    public String text() {
        StringBuilder sb = new StringBuilder();
        Iterator<Template> it = this.nodes.iterator();
        while (it.hasNext()) {
            sb.append(it.next().text());
        }
        return sb.toString();
    }

    @Override // java.lang.Iterable
    public Iterator<Template> iterator() {
        return this.nodes.iterator();
    }

    public int size() {
        return this.nodes.size();
    }

    @Override // com.github.jknack.handlebars.internal.BaseTemplate, com.github.jknack.handlebars.Template
    public List<String> collect(TagType... tagTypeArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Template> it = this.nodes.iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(it.next().collect(tagTypeArr));
        }
        return new ArrayList(linkedHashSet);
    }
}

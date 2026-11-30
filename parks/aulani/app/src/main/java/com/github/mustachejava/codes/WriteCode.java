package com.github.mustachejava.codes;

import com.github.mustachejava.DefaultMustacheFactory;
import com.github.mustachejava.TemplateContext;
import com.github.mustachejava.util.Node;
import java.io.Writer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class WriteCode extends DefaultCode {
    public WriteCode(TemplateContext templateContext, DefaultMustacheFactory defaultMustacheFactory, String str) {
        super(templateContext, defaultMustacheFactory, null, null, null);
        super.append(str);
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public void identity(Writer writer) {
        execute(writer, (Object[]) null);
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public Node invert(Node node, String str, AtomicInteger atomicInteger) {
        if (!str.substring(atomicInteger.get()).startsWith(this.appended)) {
            return null;
        }
        atomicInteger.addAndGet(this.appended.length());
        return node;
    }
}

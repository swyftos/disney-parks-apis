package com.github.mustachejava.codes;

import com.github.jknack.handlebars.io.TemplateLoader;
import com.github.mustachejava.Code;
import com.github.mustachejava.DefaultMustacheFactory;
import com.github.mustachejava.Mustache;
import com.github.mustachejava.MustacheException;
import com.github.mustachejava.TemplateContext;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class PartialCode extends DefaultCode {
    protected final String dir;
    protected final String extension;
    protected Mustache partial;
    protected int recrusionLimit;

    protected PartialCode(TemplateContext templateContext, DefaultMustacheFactory defaultMustacheFactory, Mustache mustache, String str, String str2) {
        super(templateContext, defaultMustacheFactory, mustache, str2, str);
        String strFile = templateContext.file();
        int iLastIndexOf = strFile.lastIndexOf(".");
        this.extension = iLastIndexOf == -1 ? "" : strFile.substring(iLastIndexOf);
        this.dir = strFile.substring(0, strFile.lastIndexOf(TemplateLoader.DEFAULT_PREFIX) + 1);
        this.recrusionLimit = defaultMustacheFactory.getRecursionLimit();
    }

    public PartialCode(TemplateContext templateContext, DefaultMustacheFactory defaultMustacheFactory, String str) {
        this(templateContext, defaultMustacheFactory, null, ">", str);
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public void identity(Writer writer) {
        try {
            if (this.name != null) {
                super.tag(writer, this.type);
            }
            appendText(writer);
        } catch (IOException e) {
            throw new MustacheException(e);
        }
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public Code[] getCodes() {
        Mustache mustache = this.partial;
        if (mustache == null) {
            return null;
        }
        return mustache.getCodes();
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public void setCodes(Code[] codeArr) {
        this.partial.setCodes(codeArr);
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public Writer execute(Writer writer, Object[] objArr) {
        DepthLimitedWriter depthLimitedWriter;
        if (writer instanceof DepthLimitedWriter) {
            depthLimitedWriter = (DepthLimitedWriter) writer;
        } else {
            depthLimitedWriter = new DepthLimitedWriter(writer);
        }
        if (depthLimitedWriter.incr() > this.recrusionLimit) {
            throw new MustacheException("Maximum partial recursion limit reached: " + this.recrusionLimit);
        }
        Writer writerExecute = this.partial.execute((Writer) depthLimitedWriter, objArr);
        depthLimitedWriter.decr();
        return appendText(writerExecute);
    }

    @Override // com.github.mustachejava.codes.DefaultCode, com.github.mustachejava.Code
    public synchronized void init() {
        filterText();
        Mustache mustacheCompilePartial = this.df.compilePartial(partialName());
        this.partial = mustacheCompilePartial;
        if (mustacheCompilePartial == null) {
            throw new MustacheException("Failed to compile partial: " + this.name);
        }
    }

    protected String partialName() {
        return this.df.resolvePartialPath(this.dir, this.name, this.extension);
    }
}

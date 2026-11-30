package com.github.jknack.handlebars;

import com.github.jknack.handlebars.cache.NullTemplateCache;
import com.github.jknack.handlebars.cache.TemplateCache;
import com.github.jknack.handlebars.helper.DefaultHelperRegistry;
import com.github.jknack.handlebars.internal.HbsParserFactory;
import com.github.jknack.handlebars.io.ClassPathTemplateLoader;
import com.github.jknack.handlebars.io.CompositeTemplateLoader;
import com.github.jknack.handlebars.io.StringTemplateSource;
import com.github.jknack.handlebars.io.TemplateLoader;
import com.github.jknack.handlebars.io.TemplateSource;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Array;
import java.net.URI;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class Handlebars implements HelperRegistry {
    public static final String DELIM_END = "}}";
    public static final String DELIM_START = "{{";
    private static final Logger logger = LoggerFactory.getLogger(Handlebars.class);
    private TemplateCache cache;
    private boolean deletePartialAfterMerge;
    private String endDelimiter;
    private EscapingStrategy escapingStrategy;
    private boolean infiniteLoops;
    private TemplateLoader loader;
    private ParserFactory parserFactory;
    private boolean prettyPrint;
    private HelperRegistry registry;
    private String startDelimiter;
    private boolean stringParams;

    @Override // com.github.jknack.handlebars.HelperRegistry
    public /* bridge */ /* synthetic */ HelperRegistry registerHelpers(Class cls) {
        return registerHelpers((Class<?>) cls);
    }

    public static class SafeString implements CharSequence {
        private CharSequence content;

        public SafeString(CharSequence charSequence) {
            this.content = charSequence;
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.content.length();
        }

        @Override // java.lang.CharSequence
        public char charAt(int i) {
            return this.content.charAt(i);
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int i, int i2) {
            return this.content.subSequence(i, i2);
        }

        @Override // java.lang.CharSequence
        public String toString() {
            return this.content.toString();
        }

        public int hashCode() {
            CharSequence charSequence = this.content;
            return 31 + (charSequence == null ? 0 : charSequence.hashCode());
        }

        public boolean equals(Object obj) {
            if (obj instanceof SafeString) {
                return this.content.equals(((SafeString) obj).content);
            }
            return false;
        }
    }

    public static class Utils {
        public static boolean isEmpty(Object obj) {
            boolean zBooleanValue;
            if (obj == null) {
                return true;
            }
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).size() == 0;
            }
            if (obj instanceof Iterable) {
                zBooleanValue = ((Iterable) obj).iterator().hasNext();
            } else if (obj instanceof Boolean) {
                zBooleanValue = ((Boolean) obj).booleanValue();
            } else {
                if (obj.getClass().isArray()) {
                    return Array.getLength(obj) == 0;
                }
                return (obj instanceof Number) && ((Number) obj).doubleValue() == 0.0d;
            }
            return !zBooleanValue;
        }

        public static String escapeExpression(CharSequence charSequence) {
            if (StringUtils.isEmpty(charSequence)) {
                return "";
            }
            if (charSequence instanceof SafeString) {
                return charSequence.toString();
            }
            StringBuilder sb = new StringBuilder(charSequence.length());
            for (int i = 0; i < charSequence.length(); i++) {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt == '\"') {
                    sb.append("&quot;");
                } else if (cCharAt == '<') {
                    sb.append("&lt;");
                } else if (cCharAt == '>') {
                    sb.append("&gt;");
                } else if (cCharAt == '`') {
                    sb.append("&#x60;");
                } else if (cCharAt == '&') {
                    sb.append("&amp;");
                } else if (cCharAt == '\'') {
                    sb.append("&#x27;");
                } else {
                    sb.append(cCharAt);
                }
            }
            return sb.toString();
        }
    }

    public Handlebars(TemplateLoader templateLoader) {
        this.cache = NullTemplateCache.INSTANCE;
        this.registry = new DefaultHelperRegistry();
        this.escapingStrategy = EscapingStrategy.HTML_ENTITY;
        this.parserFactory = new HbsParserFactory();
        this.startDelimiter = "{{";
        this.endDelimiter = "}}";
        with(templateLoader);
    }

    public Handlebars() {
        this(new ClassPathTemplateLoader());
    }

    public Template compile(String str) throws IOException {
        return compile(str, this.startDelimiter, this.endDelimiter);
    }

    public Template compile(String str, String str2, String str3) throws IOException {
        return compile(this.loader.sourceAt(str), str2, str3);
    }

    public Template compileInline(String str) throws IOException {
        return compileInline(str, this.startDelimiter, this.endDelimiter);
    }

    public Template compileInline(String str, String str2, String str3) throws IOException {
        Validate.notNull(str, "The input is required.", new Object[0]);
        return compile(new StringTemplateSource("inline@" + Integer.toHexString(Math.abs(str.hashCode())), str), str2, str3);
    }

    public Template compile(TemplateSource templateSource) throws IOException {
        return compile(templateSource, this.startDelimiter, this.endDelimiter);
    }

    public Template compile(TemplateSource templateSource, String str, String str2) throws IOException {
        Validate.notNull(templateSource, "The template source is required.", new Object[0]);
        Validate.notEmpty(str, "The start delimiter is required.", new Object[0]);
        Validate.notEmpty(str2, "The end delimiter is required.", new Object[0]);
        return this.cache.get(templateSource, this.parserFactory.create(this, str, str2));
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public <C> Helper<C> helper(String str) {
        return this.registry.helper(str);
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public <H> Handlebars registerHelper(String str, Helper<H> helper) {
        this.registry.registerHelper(str, helper);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public <H> Handlebars registerHelperMissing(Helper<H> helper) {
        return registerHelper(HelperRegistry.HELPER_MISSING, (Helper) helper);
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public Handlebars registerHelpers(Object obj) {
        this.registry.registerHelpers(obj);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public Handlebars registerHelpers(Class<?> cls) {
        this.registry.registerHelpers(cls);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public Handlebars registerHelpers(URI uri) throws Exception {
        this.registry.registerHelpers(uri);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public Handlebars registerHelpers(File file) throws Exception {
        this.registry.registerHelpers(file);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public Handlebars registerHelpers(String str, Reader reader) throws Exception {
        this.registry.registerHelpers(str, reader);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public Handlebars registerHelpers(String str, InputStream inputStream) throws Exception {
        this.registry.registerHelpers(str, inputStream);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public Handlebars registerHelpers(String str, String str2) throws Exception {
        this.registry.registerHelpers(str, str2);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public Set<Map.Entry<String, Helper<?>>> helpers() {
        return this.registry.helpers();
    }

    public TemplateLoader getLoader() {
        return this.loader;
    }

    public TemplateCache getCache() {
        return this.cache;
    }

    public EscapingStrategy getEscapingStrategy() {
        return this.escapingStrategy;
    }

    public boolean stringParams() {
        return this.stringParams;
    }

    public boolean prettyPrint() {
        return this.prettyPrint;
    }

    public void setPrettyPrint(boolean z) {
        this.prettyPrint = z;
    }

    public Handlebars prettyPrint(boolean z) {
        setPrettyPrint(z);
        return this;
    }

    public void setStringParams(boolean z) {
        this.stringParams = z;
    }

    public Handlebars stringParams(boolean z) {
        setStringParams(z);
        return this;
    }

    public boolean infiniteLoops() {
        return this.infiniteLoops;
    }

    public void setInfiniteLoops(boolean z) {
        this.infiniteLoops = z;
    }

    public Handlebars infiniteLoops(boolean z) {
        setInfiniteLoops(z);
        return this;
    }

    public boolean deletePartialAfterMerge() {
        return this.deletePartialAfterMerge;
    }

    public Handlebars deletePartialAfterMerge(boolean z) {
        setDeletePartialAfterMerge(z);
        return this;
    }

    public void setDeletePartialAfterMerge(boolean z) {
        this.deletePartialAfterMerge = z;
    }

    public void setEndDelimiter(String str) {
        this.endDelimiter = (String) Validate.notEmpty(str, "The endDelimiter is required.", new Object[0]);
    }

    public Handlebars endDelimiter(String str) {
        setEndDelimiter(str);
        return this;
    }

    public void setStartDelimiter(String str) {
        this.startDelimiter = (String) Validate.notEmpty(str, "The startDelimiter is required.", new Object[0]);
    }

    public Handlebars startDelimiter(String str) {
        setStartDelimiter(str);
        return this;
    }

    public Handlebars with(TemplateLoader... templateLoaderArr) {
        Validate.isTrue(templateLoaderArr.length > 0, "The template loader is required.", new Object[0]);
        this.loader = templateLoaderArr.length == 1 ? templateLoaderArr[0] : new CompositeTemplateLoader(templateLoaderArr);
        return this;
    }

    public Handlebars with(ParserFactory parserFactory) {
        this.parserFactory = (ParserFactory) Validate.notNull(parserFactory, "A parserFactory is required.", new Object[0]);
        return this;
    }

    public Handlebars with(TemplateCache templateCache) {
        this.cache = (TemplateCache) Validate.notNull(templateCache, "The template loader is required.", new Object[0]);
        return this;
    }

    public Handlebars with(HelperRegistry helperRegistry) {
        this.registry = (HelperRegistry) Validate.notNull(helperRegistry, "The registry is required.", new Object[0]);
        return this;
    }

    public Handlebars with(EscapingStrategy escapingStrategy) {
        this.escapingStrategy = (EscapingStrategy) Validate.notNull(escapingStrategy, "The escaping strategy is required.", new Object[0]);
        return this;
    }

    public ParserFactory getParserFactory() {
        return this.parserFactory;
    }

    public static void log(String str, Object... objArr) {
        logger.info(String.format(str, objArr));
    }

    public static void log(String str) {
        logger.info(str);
    }

    public static void warn(String str, Object... objArr) {
        Logger logger2 = logger;
        if (logger2.isWarnEnabled()) {
            logger2.warn(String.format(str, objArr));
        }
    }

    public static void warn(String str) {
        logger.warn(str);
    }

    public static void debug(String str, Object... objArr) {
        Logger logger2 = logger;
        if (logger2.isDebugEnabled()) {
            logger2.debug(String.format(str, objArr));
        }
    }

    public static void debug(String str) {
        logger.debug(str);
    }

    public static void error(String str, Object... objArr) {
        logger.error(String.format(str, objArr));
    }

    public static void error(String str) {
        logger.error(str);
    }
}

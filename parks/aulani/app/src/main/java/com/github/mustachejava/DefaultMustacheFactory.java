package com.github.mustachejava;

import com.github.jknack.handlebars.io.TemplateLoader;
import com.github.mustachejava.reflect.ReflectionObjectHandler;
import com.github.mustachejava.util.HtmlEscaper;
import com.google.common.base.Charsets;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.io.Files;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DefaultMustacheFactory implements MustacheFactory {
    private final File fileRoot;
    protected ListeningExecutorService les;
    protected final MustacheParser mc;
    protected final LoadingCache<String, Mustache> mustacheCache;
    protected ObjectHandler oh;
    private final ThreadLocal<Map<String, Mustache>> partialCache;
    protected int recursionLimit;
    private final String resourceRoot;
    protected final LoadingCache<FragmentKey, Mustache> templateCache;

    public String filterText(String str, boolean z) {
        return str;
    }

    @Override // com.github.mustachejava.MustacheFactory
    public String translate(String str) {
        return str;
    }

    public DefaultMustacheFactory() {
        this.mustacheCache = createMustacheCache();
        this.oh = new ReflectionObjectHandler();
        this.mc = new MustacheParser(this);
        this.templateCache = createLambdaCache();
        this.recursionLimit = 100;
        this.partialCache = new ThreadLocal<Map<String, Mustache>>() { // from class: com.github.mustachejava.DefaultMustacheFactory.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public Map<String, Mustache> initialValue() {
                return new HashMap();
            }
        };
        this.resourceRoot = null;
        this.fileRoot = null;
    }

    public DefaultMustacheFactory(String str) {
        this.mustacheCache = createMustacheCache();
        this.oh = new ReflectionObjectHandler();
        this.mc = new MustacheParser(this);
        this.templateCache = createLambdaCache();
        this.recursionLimit = 100;
        this.partialCache = new ThreadLocal<Map<String, Mustache>>() { // from class: com.github.mustachejava.DefaultMustacheFactory.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public Map<String, Mustache> initialValue() {
                return new HashMap();
            }
        };
        this.resourceRoot = str.endsWith(TemplateLoader.DEFAULT_PREFIX) ? str : str + TemplateLoader.DEFAULT_PREFIX;
        this.fileRoot = null;
    }

    public DefaultMustacheFactory(File file) {
        this.mustacheCache = createMustacheCache();
        this.oh = new ReflectionObjectHandler();
        this.mc = new MustacheParser(this);
        this.templateCache = createLambdaCache();
        this.recursionLimit = 100;
        this.partialCache = new ThreadLocal<Map<String, Mustache>>() { // from class: com.github.mustachejava.DefaultMustacheFactory.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public Map<String, Mustache> initialValue() {
                return new HashMap();
            }
        };
        if (!file.exists()) {
            throw new MustacheException(file + " does not exist");
        }
        if (!file.isDirectory()) {
            throw new MustacheException(file + " is not a directory");
        }
        this.fileRoot = file;
        this.resourceRoot = null;
    }

    public String resolvePartialPath(String str, String str2, String str3) {
        String strSimplifyPath;
        if (str2.startsWith(TemplateLoader.DEFAULT_PREFIX)) {
            strSimplifyPath = Files.simplifyPath(new File(str2 + str3).getPath());
        } else {
            strSimplifyPath = Files.simplifyPath(new File(str + str2 + str3).getPath());
        }
        return ensureForwardSlash(strSimplifyPath);
    }

    private static String ensureForwardSlash(String str) {
        return str.replace('\\', '/');
    }

    @Override // com.github.mustachejava.MustacheFactory
    public MustacheVisitor createMustacheVisitor() {
        return new DefaultMustacheVisitor(this);
    }

    @Override // com.github.mustachejava.MustacheFactory
    public Reader getReader(String str) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        StringBuilder sb = new StringBuilder();
        String str2 = this.resourceRoot;
        if (str2 == null) {
            str2 = "";
        }
        String string = sb.append(str2).append(str).toString();
        InputStream resourceAsStream = contextClassLoader.getResourceAsStream(string);
        if (resourceAsStream == null) {
            resourceAsStream = DefaultMustacheFactory.class.getClassLoader().getResourceAsStream(string);
        }
        if (resourceAsStream == null) {
            File file = this.fileRoot == null ? new File(str) : new File(this.fileRoot, str);
            if (file.exists() && file.isFile()) {
                try {
                    File file2 = this.fileRoot;
                    if (file2 == null) {
                        file2 = new File("");
                    }
                    File canonicalFile = file2.getCanonicalFile();
                    File canonicalFile2 = file.getCanonicalFile();
                    do {
                        canonicalFile2 = canonicalFile2.getParentFile();
                        if (canonicalFile2 == null) {
                            break;
                        }
                    } while (!canonicalFile2.equals(canonicalFile));
                    if (canonicalFile2 == null) {
                        throw new MustacheException("File not under root: " + canonicalFile.getAbsolutePath());
                    }
                    resourceAsStream = new FileInputStream(file);
                } catch (IOException e) {
                    throw new MustacheException("Found file, could not open: " + file, e);
                }
            }
        }
        if (resourceAsStream == null) {
            throw new MustacheException("Template '" + str + "' not found");
        }
        return new BufferedReader(new InputStreamReader(resourceAsStream, Charsets.UTF_8));
    }

    @Override // com.github.mustachejava.MustacheFactory
    public void encode(String str, Writer writer) {
        HtmlEscaper.escape(str, writer, true);
    }

    @Override // com.github.mustachejava.MustacheFactory
    public ObjectHandler getObjectHandler() {
        return this.oh;
    }

    public void setObjectHandler(ObjectHandler objectHandler) {
        this.oh = objectHandler;
    }

    public ExecutorService getExecutorService() {
        return this.les;
    }

    public void setExecutorService(ExecutorService executorService) {
        if (executorService instanceof ListeningExecutorService) {
            this.les = (ListeningExecutorService) executorService;
        } else {
            this.les = MoreExecutors.listeningDecorator(executorService);
        }
    }

    public Mustache getFragment(FragmentKey fragmentKey) {
        try {
            Mustache mustache = (Mustache) this.templateCache.get(fragmentKey);
            mustache.init();
            return mustache;
        } catch (ExecutionException e) {
            throw handle(e);
        }
    }

    private MustacheException handle(Exception exc) {
        Throwable cause = exc.getCause();
        if (cause instanceof MustacheException) {
            return (MustacheException) cause;
        }
        return new MustacheException(cause);
    }

    @Override // com.github.mustachejava.MustacheFactory
    public Mustache compile(String str) {
        try {
            Mustache mustache = (Mustache) this.mustacheCache.get(str);
            mustache.init();
            return mustache;
        } catch (UncheckedExecutionException e) {
            throw handle(e);
        } catch (ExecutionException e2) {
            throw handle(e2);
        }
    }

    @Override // com.github.mustachejava.MustacheFactory
    public Mustache compile(Reader reader, String str) {
        return compile(reader, str, "{{", "}}");
    }

    public Mustache compile(Reader reader, String str, String str2, String str3) {
        Mustache mustacheCompile = this.mc.compile(reader, str, str2, str3);
        mustacheCompile.init();
        return mustacheCompile;
    }

    public void setRecursionLimit(int i) {
        this.recursionLimit = i;
    }

    public int getRecursionLimit() {
        return this.recursionLimit;
    }

    public Mustache compilePartial(String str) {
        Map<String, Mustache> map = this.partialCache.get();
        try {
            Mustache mustacheCompile = map.get(str);
            if (mustacheCompile == null) {
                mustacheCompile = this.mc.compile(str);
                map.put(str, mustacheCompile);
                mustacheCompile.init();
            }
            return mustacheCompile;
        } finally {
            map.remove(str);
        }
    }

    protected class MustacheCacheLoader extends CacheLoader<String, Mustache> {
        protected MustacheCacheLoader() {
        }

        public Mustache load(String str) throws Exception {
            return DefaultMustacheFactory.this.mc.compile(str);
        }
    }

    protected class FragmentCacheLoader extends CacheLoader<FragmentKey, Mustache> {
        protected FragmentCacheLoader() {
        }

        public Mustache load(FragmentKey fragmentKey) throws Exception {
            StringReader stringReader = new StringReader(fragmentKey.templateText);
            TemplateContext templateContext = fragmentKey.tc;
            return DefaultMustacheFactory.this.mc.compile(stringReader, templateContext.file(), templateContext.startChars(), templateContext.endChars(), templateContext.startOfLine());
        }
    }

    protected LoadingCache<String, Mustache> createMustacheCache() {
        return CacheBuilder.newBuilder().build(new MustacheCacheLoader());
    }

    protected LoadingCache<FragmentKey, Mustache> createLambdaCache() {
        return CacheBuilder.newBuilder().build(new FragmentCacheLoader());
    }
}

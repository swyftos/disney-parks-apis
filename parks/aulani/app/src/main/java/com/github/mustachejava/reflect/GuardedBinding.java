package com.github.mustachejava.reflect;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mustachejava.Binding;
import com.github.mustachejava.Code;
import com.github.mustachejava.MustacheException;
import com.github.mustachejava.ObjectHandler;
import com.github.mustachejava.TemplateContext;
import com.github.mustachejava.codes.PartialCode;
import com.github.mustachejava.util.GuardException;
import com.github.mustachejava.util.Wrapper;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Logger;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class GuardedBinding implements Binding {
    private final Code code;
    private final String name;
    private final ObjectHandler oh;
    private volatile Wrapper[] prevWrappers;
    private Set<Wrapper> previousSet = new CopyOnWriteArraySet();
    private final TemplateContext tc;
    private static Logger logger = Logger.getLogger("mustache");
    private static boolean debug = Boolean.getBoolean("mustache.debug");

    public GuardedBinding(ObjectHandler objectHandler, String str, TemplateContext templateContext, Code code) {
        this.name = str;
        this.code = code;
        this.oh = objectHandler;
        this.tc = templateContext;
    }

    @Override // com.github.mustachejava.Binding
    public Object get(Object[] objArr) {
        Wrapper[] wrapperArr = this.prevWrappers;
        if (wrapperArr != null) {
            for (Wrapper wrapper : wrapperArr) {
                try {
                    return this.oh.coerce(wrapper.call(objArr));
                } catch (MustacheException e) {
                    throw new MustacheException("Failed: " + wrapper, e);
                } catch (GuardException unused) {
                }
            }
        }
        return this.createAndGet(objArr);
    }

    private Object createAndGet(Object[] objArr) {
        Wrapper wrapper = getWrapper(this.name, objArr);
        this.previousSet.add(wrapper);
        if (this.prevWrappers == null || this.prevWrappers.length != this.previousSet.size()) {
            Set<Wrapper> set = this.previousSet;
            this.prevWrappers = (Wrapper[]) set.toArray(new Wrapper[set.size()]);
        }
        try {
            return this.oh.coerce(wrapper.call(objArr));
        } catch (GuardException unused) {
            throw new GuardException("BUG: Unexpected guard failure: " + this.name + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.previousSet + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Arrays.asList(objArr));
        }
    }

    protected synchronized Wrapper getWrapper(String str, Object[] objArr) {
        Wrapper wrapperFind;
        wrapperFind = this.oh.find(str, objArr);
        if ((wrapperFind instanceof MissingWrapper) && debug && !(this.code instanceof PartialCode)) {
            StringBuilder sbAppend = new StringBuilder("Failed to find: ").append(str).append(" (").append(this.tc.file()).append(":").append(this.tc.line()).append(") ").append("in");
            for (Object obj : objArr) {
                if (obj != null) {
                    Class<?> cls = obj.getClass();
                    try {
                        try {
                            sbAppend.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(cls.getSimpleName());
                        } catch (Exception unused) {
                            sbAppend.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(cls.getName());
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            logger.warning(sbAppend.toString());
        }
        return wrapperFind;
    }
}

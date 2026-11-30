package com.github.mustachejava.jruby;

import com.github.mustachejava.TemplateFunction;
import com.github.mustachejava.reflect.Guard;
import com.github.mustachejava.reflect.ReflectionObjectHandler;
import com.github.mustachejava.util.Wrapper;
import java.lang.reflect.Method;
import java.util.List;
import org.jruby.RubyBoolean;
import org.jruby.RubyHash;
import org.jruby.RubyObject;
import org.jruby.RubyProc;
import org.jruby.RubySymbol;
import org.jruby.embed.ScriptingContainer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class JRubyObjectHandler extends ReflectionObjectHandler {
    private static final Method CALL_METHOD;
    private static ScriptingContainer sc = new ScriptingContainer();

    static {
        try {
            CALL_METHOD = RubyHash.class.getMethod("callMethod", String.class);
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.github.mustachejava.reflect.BaseObjectHandler, com.github.mustachejava.ObjectHandler
    public Object coerce(Object obj) {
        if (obj instanceof RubyBoolean) {
            return ((RubyBoolean) obj).toJava(Boolean.class);
        }
        if (!(obj instanceof RubyProc)) {
            return obj;
        }
        final RubyProc rubyProc = (RubyProc) obj;
        return new TemplateFunction() { // from class: com.github.mustachejava.jruby.JRubyObjectHandler.1
            public String apply(String str) {
                return (String) ((TemplateFunction) JRubyObjectHandler.sc.getInstance(rubyProc, TemplateFunction.class)).apply(str);
            }
        };
    }

    @Override // com.github.mustachejava.reflect.ReflectionObjectHandler
    protected Wrapper findWrapper(final int i, Wrapper[] wrapperArr, List<Guard> list, Object obj, final String str) {
        JRubyObjectHandler jRubyObjectHandler;
        final int i2;
        List<Guard> list2;
        final int i3;
        List<Guard> list3;
        if (obj instanceof RubyHash) {
            RubyHash rubyHash = (RubyHash) obj;
            final RubySymbol rubySymbolNewSymbol = RubySymbol.newSymbol(rubyHash.getRuntime(), str);
            if (rubyHash.containsKey(rubySymbolNewSymbol)) {
                list.add(new Guard() { // from class: com.github.mustachejava.jruby.JRubyObjectHandler.2
                    @Override // com.github.mustachejava.reflect.Guard
                    public boolean apply(Object[] objArr) {
                        return ((RubyHash) objArr[i]).containsKey(rubySymbolNewSymbol);
                    }
                });
                return createWrapper(i, wrapperArr, list, MAP_METHOD, new Object[]{rubySymbolNewSymbol});
            }
            jRubyObjectHandler = this;
            i2 = i;
            list2 = list;
            list2.add(new Guard() { // from class: com.github.mustachejava.jruby.JRubyObjectHandler.3
                @Override // com.github.mustachejava.reflect.Guard
                public boolean apply(Object[] objArr) {
                    return !((RubyHash) objArr[i2]).containsKey(rubySymbolNewSymbol);
                }
            });
        } else {
            jRubyObjectHandler = this;
            i2 = i;
            list2 = list;
        }
        if (!(obj instanceof RubyObject)) {
            i3 = i2;
            list3 = list2;
        } else {
            if (((RubyObject) obj).respondsTo(str)) {
                list2.add(new Guard() { // from class: com.github.mustachejava.jruby.JRubyObjectHandler.4
                    @Override // com.github.mustachejava.reflect.Guard
                    public boolean apply(Object[] objArr) {
                        return ((RubyObject) objArr[i2]).respondsTo(str);
                    }
                });
                return jRubyObjectHandler.createWrapper(i2, wrapperArr, list2, CALL_METHOD, new Object[]{str});
            }
            i3 = i2;
            list3 = list2;
            list3.add(new Guard() { // from class: com.github.mustachejava.jruby.JRubyObjectHandler.5
                @Override // com.github.mustachejava.reflect.Guard
                public boolean apply(Object[] objArr) {
                    return !((RubyObject) objArr[i3]).respondsTo(str);
                }
            });
        }
        return super.findWrapper(i3, wrapperArr, list3, obj, str);
    }
}

package com.github.jknack.handlebars.helper;

import android.graphics.ColorSpace;
import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.HelperRegistry;
import com.github.jknack.handlebars.internal.Files;
import com.github.jknack.handlebars.js.HandlebarsJs;
import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DefaultHelperRegistry implements HelperRegistry {
    private final Map<String, Helper<?>> helpers = new HashMap();
    private HandlebarsJs handlebarsJs = HandlebarsJs.create(this);

    public DefaultHelperRegistry() {
        registerBuiltinsHelpers(this);
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public <C> Helper<C> helper(String str) {
        Validate.notEmpty(str, "A helper's name is required.", new Object[0]);
        return (Helper) this.helpers.get(str);
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public <H> HelperRegistry registerHelper(String str, Helper<H> helper) {
        Validate.notEmpty(str, "A helper's name is required.", new Object[0]);
        Validate.notNull(helper, "A helper is required.", new Object[0]);
        if (this.helpers.put(str, helper) != null) {
            Handlebars.warn("Helper '%s' has been replaced by '%s'", str, helper);
        }
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public <H> HelperRegistry registerHelperMissing(Helper<H> helper) {
        return registerHelper(HelperRegistry.HELPER_MISSING, helper);
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public HelperRegistry registerHelpers(Object obj) {
        Validate.notNull(obj, "The helper source is required.", new Object[0]);
        Validate.isTrue(!(obj instanceof String), "java.lang.String isn't a helper source.", new Object[0]);
        try {
            if (obj instanceof File) {
                return registerHelpers((File) obj);
            }
            if (obj instanceof URI) {
                return registerHelpers((URI) obj);
            }
            if (obj instanceof Class) {
                return registerHelpers((Class<?>) obj);
            }
            registerDynamicHelper(obj, obj.getClass());
            return this;
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            throw new IllegalArgumentException("Can't register helpres", e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.jknack.handlebars.HelperRegistry
    public HelperRegistry registerHelpers(Class<?> cls) {
        Validate.notNull(cls, "The helper source is required.", new Object[0]);
        if (Enum.class.isAssignableFrom(cls)) {
            for (ColorSpace.Named named : (Enum[]) cls.getEnumConstants()) {
                Validate.isTrue(named instanceof Helper, "'%s' isn't a helper.", new Object[]{named.name()});
                registerHelper(named.name(), (Helper) named);
            }
            return this;
        }
        registerDynamicHelper(null, cls);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public HelperRegistry registerHelpers(URI uri) throws Exception {
        return registerHelpers(uri.getPath(), Files.read(uri.toString()));
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public HelperRegistry registerHelpers(File file) throws Exception {
        return registerHelpers(file.getAbsolutePath(), Files.read(file));
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public HelperRegistry registerHelpers(String str, Reader reader) throws Exception {
        return registerHelpers(str, Files.read(reader));
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public HelperRegistry registerHelpers(String str, InputStream inputStream) throws Exception {
        return registerHelpers(str, Files.read(inputStream));
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public HelperRegistry registerHelpers(String str, String str2) throws Exception {
        Validate.notNull(str, "The filename is required.", new Object[0]);
        Validate.notEmpty(str2, "The source is required.", new Object[0]);
        this.handlebarsJs.registerHelpers(str, str2);
        return this;
    }

    @Override // com.github.jknack.handlebars.HelperRegistry
    public Set<Map.Entry<String, Helper<?>>> helpers() {
        return this.helpers.entrySet();
    }

    private void registerDynamicHelper(Object obj, Class<?> cls) {
        int i;
        int size = this.helpers.size();
        if (cls != Object.class) {
            HashSet hashSet = new HashSet();
            i = 0;
            for (Method method : cls.getDeclaredMethods()) {
                boolean zIsPublic = Modifier.isPublic(method.getModifiers());
                String name = method.getName();
                if (zIsPublic && CharSequence.class.isAssignableFrom(method.getReturnType())) {
                    boolean zIsStatic = Modifier.isStatic(method.getModifiers());
                    if (obj != null || zIsStatic) {
                        if (this.helpers.containsKey(name)) {
                            i++;
                        }
                        Validate.isTrue(hashSet.add(name), "name conflict found: " + name, new Object[0]);
                        registerHelper(name, new MethodHelper(method, obj));
                    }
                }
            }
        } else {
            i = 0;
        }
        Validate.isTrue(size + i != this.helpers.size(), "No helper method was found in: " + cls.getName(), new Object[0]);
    }

    private static void registerBuiltinsHelpers(HelperRegistry helperRegistry) {
        helperRegistry.registerHelper(WithHelper.NAME, WithHelper.INSTANCE);
        helperRegistry.registerHelper(IfHelper.NAME, IfHelper.INSTANCE);
        helperRegistry.registerHelper(UnlessHelper.NAME, UnlessHelper.INSTANCE);
        helperRegistry.registerHelper(EachHelper.NAME, EachHelper.INSTANCE);
        helperRegistry.registerHelper(EmbeddedHelper.NAME, EmbeddedHelper.INSTANCE);
        helperRegistry.registerHelper(BlockHelper.NAME, BlockHelper.INSTANCE);
        helperRegistry.registerHelper(PartialHelper.NAME, PartialHelper.INSTANCE);
        helperRegistry.registerHelper(PrecompileHelper.NAME, PrecompileHelper.INSTANCE);
        helperRegistry.registerHelper("i18n", I18nHelper.i18n);
        helperRegistry.registerHelper("i18nJs", I18nHelper.i18nJs);
    }
}

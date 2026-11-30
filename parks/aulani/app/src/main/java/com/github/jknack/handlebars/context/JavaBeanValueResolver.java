package com.github.jknack.handlebars.context;

import com.github.jknack.handlebars.ValueResolver;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class JavaBeanValueResolver extends MethodValueResolver {
    private static final String GET_PREFIX = "get";
    public static final ValueResolver INSTANCE = new JavaBeanValueResolver();
    private static final String IS_PREFIX = "is";

    @Override // com.github.jknack.handlebars.context.MethodValueResolver, com.github.jknack.handlebars.context.MemberValueResolver
    public boolean matches(Method method, String str) {
        boolean zIsStatic = isStatic(method);
        boolean zIsPublic = isPublic(method);
        boolean zEquals = method.getName().equals(javaBeanMethod(GET_PREFIX, str));
        boolean zEquals2 = method.getName().equals(javaBeanMethod(IS_PREFIX, str));
        int length = method.getParameterTypes().length;
        if (!zIsStatic && zIsPublic && length == 0) {
            return zEquals || zEquals2;
        }
        return false;
    }

    private static String javaBeanMethod(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.setCharAt(str.length(), Character.toUpperCase(str2.charAt(0)));
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.jknack.handlebars.context.MethodValueResolver, com.github.jknack.handlebars.context.MemberValueResolver
    public String memberName(Method method) {
        String strSubstring;
        String name = method.getName();
        if (name.startsWith(GET_PREFIX)) {
            strSubstring = name.substring(GET_PREFIX.length());
        } else {
            if (!name.startsWith(IS_PREFIX)) {
                return name;
            }
            strSubstring = name.substring(IS_PREFIX.length());
        }
        if (strSubstring.length() > 0) {
            return Character.toLowerCase(strSubstring.charAt(0)) + strSubstring.substring(1);
        }
        return method.getName();
    }
}

package com.disney.wdpro.tangram.core.resolver;

import com.disney.wdpro.tangram.TangramBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u0000 \u000b*\u0004\b\u0000\u0010\u00012\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00010\u0003\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram/core/resolver/ClassResolver;", "C", "Lcom/disney/wdpro/tangram/core/resolver/BaseResolver;", "Ljava/lang/Class;", "<init>", "()V", "create", "type", "", "(Ljava/lang/String;)Ljava/lang/Object;", "TypeNotFoundException", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ClassResolver<C> extends BaseResolver<Class<? extends C>, C> {
    private static final String TAG = "ClassResolver";

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/tangram/core/resolver/ClassResolver$TypeNotFoundException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "<init>", "(Ljava/lang/String;)V", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TypeNotFoundException extends RuntimeException {
        public TypeNotFoundException(String str) {
            super(str);
        }
    }

    @Override // com.disney.wdpro.tangram.core.resolver.Resolver
    public C create(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Class<? extends C> cls = getMSparseArray().get(type);
        if (cls == null) {
            if (!TangramBuilder.isPrintLog()) {
                return null;
            }
            throw new TypeNotFoundException("Can not find type: " + type + " in ClassResolver");
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            if (!TangramBuilder.isPrintLog()) {
                return null;
            }
            e.getMessage();
            return null;
        } catch (InstantiationException e2) {
            if (!TangramBuilder.isPrintLog()) {
                return null;
            }
            e2.getMessage();
            return null;
        }
    }
}

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface JavaArrayType extends JavaType {
    @NotNull
    JavaType getComponentType();
}

package com.github.mustachejava.reflect.guards;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mustachejava.ObjectHandler;
import com.github.mustachejava.reflect.Guard;
import com.github.mustachejava.reflect.ReflectionObjectHandler;
import com.github.mustachejava.util.Wrapper;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MapGuard implements Guard {
    protected final boolean contains;
    protected final String name;
    protected final ObjectHandler oh;
    protected final int scopeIndex;
    protected final Wrapper[] wrappers;

    public MapGuard(ObjectHandler objectHandler, int i, String str, boolean z, Wrapper[] wrapperArr) {
        this.oh = objectHandler;
        this.scopeIndex = i;
        this.name = str;
        this.contains = z;
        this.wrappers = wrapperArr;
    }

    @Override // com.github.mustachejava.reflect.Guard
    public boolean apply(Object[] objArr) {
        Object objUnwrap = ReflectionObjectHandler.unwrap(this.oh, this.scopeIndex, this.wrappers, objArr);
        if (!(objUnwrap instanceof Map)) {
            return false;
        }
        Map map = (Map) objUnwrap;
        if (this.contains) {
            return map.containsKey(this.name);
        }
        return !map.containsKey(this.name);
    }

    public String toString() {
        return "[MapGuard: " + this.scopeIndex + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.name + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.contains + "]";
    }
}

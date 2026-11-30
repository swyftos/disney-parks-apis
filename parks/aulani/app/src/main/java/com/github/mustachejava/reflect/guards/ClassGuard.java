package com.github.mustachejava.reflect.guards;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mustachejava.reflect.Guard;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ClassGuard implements Guard {
    protected final Class classGuard;
    protected final int scopeIndex;

    public ClassGuard(int i, Object obj) {
        this.scopeIndex = i;
        this.classGuard = obj == null ? null : obj.getClass();
    }

    public int hashCode() {
        Class cls = this.classGuard;
        if (cls == null) {
            return 0;
        }
        return cls.hashCode();
    }

    public boolean equals(Object obj) {
        ClassGuard classGuard = (ClassGuard) obj;
        if (!(obj instanceof ClassGuard)) {
            return false;
        }
        Class cls = this.classGuard;
        Class cls2 = classGuard.classGuard;
        if (cls == null) {
            return cls == cls2;
        }
        return cls.equals(cls2);
    }

    @Override // com.github.mustachejava.reflect.Guard
    public boolean apply(Object[] objArr) {
        if (objArr != null) {
            int length = objArr.length;
            int i = this.scopeIndex;
            if (length > i) {
                Object obj = objArr[i];
                return (obj == null || this.classGuard == obj.getClass()) && (obj != null || this.classGuard == null);
            }
        }
        return false;
    }

    public String toString() {
        return "[ClassGuard: " + this.scopeIndex + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.classGuard.getName() + "]";
    }
}

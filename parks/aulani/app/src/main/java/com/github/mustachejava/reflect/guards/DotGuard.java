package com.github.mustachejava.reflect.guards;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mustachejava.reflect.Guard;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DotGuard implements Guard {
    private final Class classGuard;
    private final String lookup;
    private final int scopeIndex;

    @Override // com.github.mustachejava.reflect.Guard
    public boolean apply(Object[] objArr) {
        return true;
    }

    public DotGuard(String str, int i, Object obj) {
        this.lookup = str;
        this.scopeIndex = i;
        this.classGuard = obj.getClass();
    }

    public int hashCode() {
        return (((this.lookup.hashCode() * 43) + this.scopeIndex) * 43) + this.classGuard.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof DotGuard) {
            DotGuard dotGuard = (DotGuard) obj;
            if (this.scopeIndex == dotGuard.scopeIndex && this.lookup.equals(dotGuard.lookup) && this.classGuard.equals(dotGuard.classGuard)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "[DotGuard: " + this.lookup + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.scopeIndex + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.classGuard.getName() + "]";
    }
}

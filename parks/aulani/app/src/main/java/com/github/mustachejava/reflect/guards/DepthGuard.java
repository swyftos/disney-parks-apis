package com.github.mustachejava.reflect.guards;

import com.github.mustachejava.reflect.Guard;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DepthGuard implements Guard {
    protected final int length;

    public DepthGuard(int i) {
        this.length = i;
    }

    public int hashCode() {
        return this.length;
    }

    public boolean equals(Object obj) {
        return (obj instanceof DepthGuard) && this.length == ((DepthGuard) obj).length;
    }

    @Override // com.github.mustachejava.reflect.Guard
    public boolean apply(Object[] objArr) {
        return objArr != null && this.length == objArr.length;
    }

    public String toString() {
        return "[DepthGuard: " + this.length + "]";
    }
}

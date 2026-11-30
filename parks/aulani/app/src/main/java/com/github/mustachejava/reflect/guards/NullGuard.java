package com.github.mustachejava.reflect.guards;

import com.github.mustachejava.reflect.Guard;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class NullGuard implements Guard {
    @Override // com.github.mustachejava.reflect.Guard
    public boolean apply(Object[] objArr) {
        return objArr[0] == null;
    }

    public String toString() {
        return "[NullGuard]";
    }
}

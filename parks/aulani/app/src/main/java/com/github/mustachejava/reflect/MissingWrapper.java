package com.github.mustachejava.reflect;

import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MissingWrapper extends GuardedWrapper {
    private final String name;

    public MissingWrapper(String str, Guard[] guardArr) {
        super(guardArr);
        this.name = str;
    }

    @Override // com.github.mustachejava.reflect.GuardedWrapper
    public String toString() {
        return "[Missing: " + this.name + " Guards: " + Arrays.asList(this.guards) + "]";
    }
}

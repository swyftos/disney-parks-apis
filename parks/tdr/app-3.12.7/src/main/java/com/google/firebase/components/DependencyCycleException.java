package com.google.firebase.components;

import C5.c;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class DependencyCycleException extends DependencyException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<c<?>> f31763a;

    public DependencyCycleException(List<c<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f31763a = list;
    }
}

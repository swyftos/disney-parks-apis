package com.google.protobuf;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface f0 extends List {
    Object getRaw(int i);

    List<?> getUnderlyingElements();

    f0 getUnmodifiableView();

    void s(h hVar);
}

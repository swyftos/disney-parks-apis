package com.github.mustachejava;

import com.github.mustachejava.util.Node;
import java.io.Writer;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface Code {
    void append(String str);

    Object clone();

    Object clone(Set<Code> set);

    Writer execute(Writer writer, Object obj);

    Writer execute(Writer writer, Object[] objArr);

    Code[] getCodes();

    void identity(Writer writer);

    void init();

    Node invert(Node node, String str, AtomicInteger atomicInteger);

    void setCodes(Code[] codeArr);
}

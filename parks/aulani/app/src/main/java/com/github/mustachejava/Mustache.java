package com.github.mustachejava;

import com.github.mustachejava.util.Node;
import java.io.Writer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface Mustache extends Code {
    @Override // com.github.mustachejava.Code
    void append(String str);

    @Override // com.github.mustachejava.Code
    Object clone();

    @Override // com.github.mustachejava.Code
    Writer execute(Writer writer, Object obj);

    @Override // com.github.mustachejava.Code
    Writer execute(Writer writer, Object[] objArr);

    @Override // com.github.mustachejava.Code
    Code[] getCodes();

    @Override // com.github.mustachejava.Code
    void identity(Writer writer);

    @Override // com.github.mustachejava.Code
    void init();

    Node invert(String str);

    Writer run(Writer writer, Object[] objArr);

    @Override // com.github.mustachejava.Code
    void setCodes(Code[] codeArr);
}

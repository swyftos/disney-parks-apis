package com.github.jknack.handlebars;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface Lambda<C, O> {
    O apply(C c, Template template) throws IOException;
}

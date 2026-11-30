package com.github.jknack.handlebars;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface Helper<T> {
    CharSequence apply(T t, Options options) throws IOException;
}

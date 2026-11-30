package com.github.jknack.handlebars.io;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface TemplateSource {
    String content() throws IOException;

    String filename();

    long lastModified();
}

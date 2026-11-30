package com.github.jknack.handlebars;

import com.github.jknack.handlebars.io.TemplateSource;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface Parser {
    Template parse(TemplateSource templateSource) throws IOException;
}

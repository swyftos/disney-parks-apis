package com.github.jknack.handlebars.io;

import org.apache.commons.lang3.builder.HashCodeBuilder;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class AbstractTemplateSource implements TemplateSource {
    public int hashCode() {
        return new HashCodeBuilder().append(filename()).append(lastModified()).build().intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TemplateSource) {
            TemplateSource templateSource = (TemplateSource) obj;
            if (filename().equals(templateSource.filename()) && lastModified() == templateSource.lastModified()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return filename();
    }
}

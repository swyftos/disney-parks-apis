package org.antlr.v4.runtime.tree.pattern;

import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
class TagChunk extends Chunk {
    private final String label;
    private final String tag;

    public TagChunk(String str) {
        this(null, str);
    }

    public TagChunk(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            throw new IllegalArgumentException("tag cannot be null or empty");
        }
        this.label = str;
        this.tag = str2;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getLabel() {
        return this.label;
    }

    public String toString() {
        if (this.label != null) {
            return this.label + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + this.tag;
        }
        return this.tag;
    }
}

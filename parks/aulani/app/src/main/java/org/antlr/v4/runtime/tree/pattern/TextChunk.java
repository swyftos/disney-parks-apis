package org.antlr.v4.runtime.tree.pattern;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
class TextChunk extends Chunk {
    private final String text;

    public TextChunk(String str) {
        if (str == null) {
            throw new IllegalArgumentException("text cannot be null");
        }
        this.text = str;
    }

    public final String getText() {
        return this.text;
    }

    public String toString() {
        return "'" + this.text + "'";
    }
}

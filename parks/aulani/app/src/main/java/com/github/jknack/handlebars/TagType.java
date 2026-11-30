package com.github.jknack.handlebars;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public enum TagType {
    VAR,
    AMP_VAR,
    TRIPLE_VAR,
    SUB_EXPRESSION,
    SECTION { // from class: com.github.jknack.handlebars.TagType.1
        @Override // com.github.jknack.handlebars.TagType
        public boolean inline() {
            return false;
        }
    };

    public boolean inline() {
        return true;
    }
}

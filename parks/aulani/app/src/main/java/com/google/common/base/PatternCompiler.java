package com.google.common.base;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
@ElementTypesAreNonnullByDefault
interface PatternCompiler {
    CommonPattern compile(String pattern);

    boolean isPcreLike();
}

package io.cucumber.cucumberexpressions;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
class DefaultPatternCompiler implements PatternCompiler {
    DefaultPatternCompiler() {
    }

    @Override // io.cucumber.cucumberexpressions.PatternCompiler
    public Pattern compile(String str, int i) {
        return Pattern.compile(str, i);
    }
}

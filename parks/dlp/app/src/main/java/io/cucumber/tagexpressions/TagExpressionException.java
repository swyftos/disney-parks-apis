package io.cucumber.tagexpressions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public class TagExpressionException extends RuntimeException {
    public TagExpressionException(String str, Object... objArr) {
        super(String.format(str, objArr));
    }
}

package com.adobe.marketing.mobile.rulesengine;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OperandMustacheToken<T> implements Operand<T> {
    private static final String LOG_TAG = "OperandMustacheToken";
    private final MustacheToken mustacheToken;
    private final Class<T> tClass;

    public OperandMustacheToken(String str, Class<T> cls) {
        List<Segment> list = TemplateParser.parse(str);
        this.mustacheToken = (list.size() <= 0 || !(list.get(0) instanceof SegmentToken)) ? null : ((SegmentToken) list.get(0)).getMustacheToken();
        this.tClass = cls;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Operand
    public T resolve(Context context) {
        MustacheToken mustacheToken = this.mustacheToken;
        if (mustacheToken == null) {
            return null;
        }
        try {
            return this.tClass.cast(mustacheToken.resolve(context.tokenFinder, context.transformer));
        } catch (ClassCastException unused) {
            return null;
        }
    }
}

package org.jsoup;

import org.jsoup.nodes.Document;
import org.jsoup.parser.Parser;

/* JADX INFO: loaded from: classes7.dex */
public class Jsoup {
    private Jsoup() {
    }

    public static Document parse(String str) {
        return Parser.parse(str, "");
    }
}

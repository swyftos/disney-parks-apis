package io.card.payment;

/* JADX INFO: loaded from: classes3.dex */
public class CardIONativeLibsConfig {
    private static String alternativeLibsPath;

    public static void init(String str) {
        alternativeLibsPath = str;
    }

    static String getAlternativeLibsPath() {
        return alternativeLibsPath;
    }
}

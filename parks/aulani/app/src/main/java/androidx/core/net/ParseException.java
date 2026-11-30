package androidx.core.net;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public class ParseException extends RuntimeException {
    public final String response;

    ParseException(String str) {
        super(str);
        this.response = str;
    }
}

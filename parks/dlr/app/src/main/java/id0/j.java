package id0;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class j {
    private StringBuilder a;
    private StringBuilder b;
    private Charset c;

    public j() {
        this.c = StandardCharsets.ISO_8859_1;
        this.a = new StringBuilder();
    }

    private void g() {
        Charset charset = this.c;
        Charset charset2 = StandardCharsets.ISO_8859_1;
        if (charset.equals(charset2)) {
            if (this.a.length() > 0) {
                StringBuilder sb = this.b;
                if (sb == null) {
                    this.b = this.a;
                    this.a = new StringBuilder();
                    return;
                } else {
                    sb.append((CharSequence) this.a);
                    this.a = new StringBuilder();
                    return;
                }
            }
            return;
        }
        if (this.a.length() > 0) {
            byte[] bytes = this.a.toString().getBytes(charset2);
            this.a = new StringBuilder();
            StringBuilder sb2 = this.b;
            if (sb2 == null) {
                this.b = new StringBuilder(new String(bytes, this.c));
            } else {
                sb2.append(new String(bytes, this.c));
            }
        }
    }

    public void a(byte b) {
        this.a.append((char) (b & 255));
    }

    public void b(char c) {
        this.a.append((char) (c & 255));
    }

    public void c(int i) {
        d(String.valueOf(i));
    }

    public void d(String str) {
        this.a.append(str);
    }

    public void e(StringBuilder sb) {
        g();
        this.b.append((CharSequence) sb);
    }

    public void f(int i) throws com.google.zxing.h {
        g();
        d characterSetECIByValue = d.getCharacterSetECIByValue(i);
        if (characterSetECIByValue == null) {
            throw com.google.zxing.h.a();
        }
        this.c = characterSetECIByValue.getCharset();
    }

    public boolean h() {
        if (this.a.length() != 0) {
            return false;
        }
        StringBuilder sb = this.b;
        return sb == null || sb.length() == 0;
    }

    public int i() {
        return toString().length();
    }

    public String toString() {
        g();
        StringBuilder sb = this.b;
        return sb == null ? "" : sb.toString();
    }

    public j(int i) {
        this.c = StandardCharsets.ISO_8859_1;
        this.a = new StringBuilder(i);
    }
}

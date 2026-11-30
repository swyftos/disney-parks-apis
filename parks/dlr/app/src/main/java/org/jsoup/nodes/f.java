package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class f extends h {
    private a j;
    private org.jsoup.parser.g k;
    private b l;
    private String m;
    private boolean n;

    public static class a implements Cloneable {
        private Charset b;
        i.b d;
        private i.c a = i.c.base;
        private ThreadLocal<CharsetEncoder> c = new ThreadLocal<>();
        private boolean e = true;
        private boolean f = false;
        private int g = 1;
        private EnumC0070a h = EnumC0070a.html;

        /* JADX INFO: renamed from: org.jsoup.nodes.f$a$a, reason: collision with other inner class name */
        public enum EnumC0070a {
            html,
            xml
        }

        public a() {
            b(Charset.forName("UTF8"));
        }

        public a a(String str) {
            b(Charset.forName(str));
            return this;
        }

        public a b(Charset charset) {
            this.b = charset;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a clone() {
            try {
                a aVar = (a) super.clone();
                aVar.a(this.b.name());
                aVar.a = i.c.valueOf(this.a.name());
                return aVar;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

        CharsetEncoder d() {
            CharsetEncoder charsetEncoder = this.c.get();
            return charsetEncoder != null ? charsetEncoder : h();
        }

        public i.c e() {
            return this.a;
        }

        public int f() {
            return this.g;
        }

        public boolean g() {
            return this.f;
        }

        CharsetEncoder h() {
            CharsetEncoder charsetEncoderNewEncoder = this.b.newEncoder();
            this.c.set(charsetEncoderNewEncoder);
            this.d = i.b.byName(charsetEncoderNewEncoder.charset().name());
            return charsetEncoderNewEncoder;
        }

        public a i(boolean z) {
            this.e = z;
            return this;
        }

        public boolean j() {
            return this.e;
        }

        public EnumC0070a k() {
            return this.h;
        }
    }

    public enum b {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public f(String str) {
        super(org.jsoup.parser.h.p("#root", org.jsoup.parser.f.c), str);
        this.j = new a();
        this.l = b.noQuirks;
        this.n = false;
        this.m = str;
    }

    @Override // org.jsoup.nodes.h, org.jsoup.nodes.m
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public f g0() {
        f fVar = (f) super.g0();
        fVar.j = this.j.clone();
        return fVar;
    }

    public a P0() {
        return this.j;
    }

    public f Q0(org.jsoup.parser.g gVar) {
        this.k = gVar;
        return this;
    }

    public org.jsoup.parser.g R0() {
        return this.k;
    }

    public b S0() {
        return this.l;
    }

    public f T0(b bVar) {
        this.l = bVar;
        return this;
    }

    @Override // org.jsoup.nodes.h, org.jsoup.nodes.m
    public String w() {
        return "#document";
    }

    @Override // org.jsoup.nodes.m
    public String y() {
        return super.s0();
    }
}

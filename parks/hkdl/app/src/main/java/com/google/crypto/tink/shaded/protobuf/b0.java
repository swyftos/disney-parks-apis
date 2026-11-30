package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class b0 extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;
    private s0 a;
    private boolean b;

    public static class a extends b0 {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(String str) {
            super(str);
        }
    }

    public b0(String str) {
        super(str);
        this.a = null;
    }

    static b0 b() {
        return new b0("Protocol message end-group tag did not match expected tag.");
    }

    static b0 c() {
        return new b0("Protocol message contained an invalid tag (zero).");
    }

    static b0 d() {
        return new b0("Protocol message had invalid UTF-8.");
    }

    static a e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    static b0 f() {
        return new b0("CodedInputStream encountered a malformed varint.");
    }

    static b0 g() {
        return new b0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static b0 h() {
        return new b0("Failed to parse the message.");
    }

    static b0 i() {
        return new b0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    static b0 l() {
        return new b0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static b0 m() {
        return new b0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    boolean a() {
        return this.b;
    }

    void j() {
        this.b = true;
    }

    public b0 k(s0 s0Var) {
        this.a = s0Var;
        return this;
    }

    public b0(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.a = null;
    }
}

package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class n0 extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;
    private k1 a;
    private boolean b;

    public static class a extends n0 {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(String str) {
            super(str);
        }
    }

    public n0(String str) {
        super(str);
        this.a = null;
    }

    static n0 b() {
        return new n0("Protocol message end-group tag did not match expected tag.");
    }

    static n0 c() {
        return new n0("Protocol message contained an invalid tag (zero).");
    }

    static n0 d() {
        return new n0("Protocol message had invalid UTF-8.");
    }

    static a e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    static n0 f() {
        return new n0("CodedInputStream encountered a malformed varint.");
    }

    static n0 g() {
        return new n0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static n0 h() {
        return new n0("Failed to parse the message.");
    }

    static n0 i() {
        return new n0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    static n0 l() {
        return new n0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static n0 m() {
        return new n0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    boolean a() {
        return this.b;
    }

    void j() {
        this.b = true;
    }

    public n0 k(k1 k1Var) {
        this.a = k1Var;
        return this;
    }

    public IOException n() {
        return getCause() instanceof IOException ? (IOException) getCause() : this;
    }

    public n0(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.a = null;
    }
}

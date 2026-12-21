package androidx.media3.extractor.flv;

import M0.v;
import androidx.media3.common.ParserException;
import p042d1.O;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O f20855a;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    protected TagPayloadReader(O o10) {
        this.f20855a = o10;
    }

    public final boolean a(v vVar, long j10) throws ParserException {
        return b(vVar) && c(vVar, j10);
    }

    protected abstract boolean b(v vVar) throws ParserException;

    protected abstract boolean c(v vVar, long j10) throws ParserException;
}

package androidx.media3.extractor.flv;

import N0.v;
import androidx.media3.common.ParserException;
import p023e1.O;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O f11503a;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    protected TagPayloadReader(O o5) {
        this.f11503a = o5;
    }

    public final boolean a(v vVar, long j5) throws ParserException {
        return b(vVar) && c(vVar, j5);
    }

    protected abstract boolean b(v vVar) throws ParserException;

    protected abstract boolean c(v vVar, long j5) throws ParserException;
}

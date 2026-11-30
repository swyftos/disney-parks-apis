package org.apache.tika.mime;

import com.disney.wdpro.family_and_friends_ui.util.Constants;
import java.io.IOException;
import org.apache.commons.io.input.i;
import org.apache.tika.detect.MagicDetector;
import org.apache.tika.metadata.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
class MagicMatch implements Clause {
    private MagicDetector detector = null;
    private final String mask;
    private final MediaType mediaType;
    private final String offset;
    private final String type;
    private final String value;

    MagicMatch(MediaType mediaType, String str, String str2, String str3, String str4) {
        this.mediaType = mediaType;
        this.type = str;
        this.offset = str2;
        this.value = str3;
        this.mask = str4;
    }

    private synchronized MagicDetector getDetector() {
        try {
            if (this.detector == null) {
                this.detector = MagicDetector.parse(this.mediaType, this.type, this.offset, this.value, this.mask);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.detector;
    }

    @Override // org.apache.tika.mime.Clause
    public boolean eval(byte[] bArr) {
        try {
            return getDetector().detect(i.b().p(bArr).o(), new Metadata()) != MediaType.OCTET_STREAM;
        } catch (IOException unused) {
        }
    }

    @Override // org.apache.tika.mime.Clause
    public int size() {
        return getDetector().getLength();
    }

    public String toString() {
        return this.mediaType.toString() + Constants.WHITE_SPACE_STRING + this.type + Constants.WHITE_SPACE_STRING + this.offset + Constants.WHITE_SPACE_STRING + this.value + Constants.WHITE_SPACE_STRING + this.mask;
    }
}

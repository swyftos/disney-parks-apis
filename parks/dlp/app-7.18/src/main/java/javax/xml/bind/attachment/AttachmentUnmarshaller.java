package javax.xml.bind.attachment;

import javax.activation.DataHandler;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public abstract class AttachmentUnmarshaller {
    public abstract byte[] getAttachmentAsByteArray(String str);

    public abstract DataHandler getAttachmentAsDataHandler(String str);

    public boolean isXOPPackage() {
        return false;
    }
}

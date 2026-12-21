package org.jivesoftware.smackx.filetransfer;

import org.jivesoftware.smack.SmackException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class FileTransferException extends SmackException {
    private static final long serialVersionUID = 1;

    public static class NoAcceptableTransferMechanisms extends FileTransferException {
        private static final long serialVersionUID = 1;
    }

    public static class NoStreamMethodsOfferedException extends FileTransferException {
        private static final long serialVersionUID = 1;
    }
}
